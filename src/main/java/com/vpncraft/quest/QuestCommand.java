package com.vpncraft.quest;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.suggestion.SuggestionProvider;

import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

import com.vpncraft.data.AppCategory;

import java.util.Arrays;

/**
 * {@code /vpncraft quest complete <player> <category> <stage>} — a stand-in
 * for full NPC dialogue trees (out of scope for this scaffold). An
 * NPC-dialogue mod, a datapack function, or a quest-giving villager
 * profession can all drive progression through this one command instead of
 * needing their own hook into {@link QuestManager}.
 */
public final class QuestCommand {

	private QuestCommand() {
	}

	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
		var categoryArg = com.mojang.brigadier.arguments.StringArgumentType.word();

		dispatcher.register(CommandManager.literal("vpncraft")
				.then(CommandManager.literal("quest")
						.then(CommandManager.literal("complete")
								.requires(source -> source.hasPermissionLevel(2))
								.then(CommandManager.argument("player", EntityArgumentType.player())
										.then(CommandManager.argument("category", categoryArg)
												.suggests(QuestCommand::suggestCategories)
												.then(CommandManager.argument("stage", categoryArg)
														.suggests(QuestCommand::suggestStages)
														.executes(QuestCommand::execute)))))));
	}

	private static java.util.concurrent.CompletableFuture<com.mojang.brigadier.suggestion.Suggestions> suggestCategories(
			com.mojang.brigadier.context.CommandContext<ServerCommandSource> context,
			com.mojang.brigadier.suggestion.SuggestionsBuilder builder) {
		Arrays.stream(AppCategory.values())
				.filter(AppCategory::isFlexEligible)
				.map(c -> c.name().toLowerCase())
				.forEach(builder::suggest);
		return builder.buildFuture();
	}

	private static java.util.concurrent.CompletableFuture<com.mojang.brigadier.suggestion.Suggestions> suggestStages(
			com.mojang.brigadier.context.CommandContext<ServerCommandSource> context,
			com.mojang.brigadier.suggestion.SuggestionsBuilder builder) {
		Arrays.stream(QuestStage.values()).map(s -> s.name().toLowerCase()).forEach(builder::suggest);
		return builder.buildFuture();
	}

	private static int execute(com.mojang.brigadier.context.CommandContext<ServerCommandSource> context)
			throws com.mojang.brigadier.exceptions.CommandSyntaxException {
		ServerPlayerEntity player = EntityArgumentType.getPlayer(context, "player");
		String categoryName = StringArgumentType.getString(context, "category").toUpperCase();
		String stageName = StringArgumentType.getString(context, "stage").toUpperCase();

		AppCategory category;
		QuestStage stage;
		try {
			category = AppCategory.valueOf(categoryName);
			stage = QuestStage.valueOf(stageName);
		} catch (IllegalArgumentException e) {
			context.getSource().sendError(Text.literal("Unknown category or stage."));
			return 0;
		}

		boolean completed = QuestManager.complete(player, category, stage);
		if (!completed) {
			context.getSource().sendError(Text.literal(
					"Quest not completed — already done, out of order, or category has no quest line."));
			return 0;
		}

		context.getSource().sendFeedback(() -> Text.literal(
				player.getName().getString() + " completed " + category + " / " + stage), true);
		return 1;
	}
}
