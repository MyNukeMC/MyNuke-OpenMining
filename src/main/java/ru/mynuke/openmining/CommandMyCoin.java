package ru.mynuke.openmining;

import com.mojang.authlib.GameProfile;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentTranslation;

import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * /mycoin [balance [игрок]] | give|take|set <игрок> <сумма> | item
 * balance и item доступны всем, give/take/set — операторам (уровень 2).
 * Все сообщения — ключи локализации (assets/mynukeopenmining/lang).
 */
public class CommandMyCoin extends CommandBase {
    @Override
    public String getName() {
        return "mycoin";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return "command.mynukeopenmining.mycoin.usage";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        CoinData d = CoinData.get();
        if (d == null) throw new CommandException("command.mynukeopenmining.no_data");
        String sub = args.length == 0 ? "balance" : args[0].toLowerCase();

        if (sub.equals("item")) {
            if (!(sender instanceof EntityPlayer)) throw new WrongUsageException(getUsage(sender));
            ItemStack s = ((EntityPlayer) sender).getHeldItemMainhand();
            String ocName = GpuInfo.ocName(s);
            if (s.isEmpty() || ocName == null) {
                sender.sendMessage(new TextComponentTranslation("message.mynukeopenmining.item_none"));
                return;
            }
            int t = GpuInfo.tierOf(s);
            sender.sendMessage(new TextComponentTranslation("message.mynukeopenmining.item_info", ocName,
                    t > 0 ? new TextComponentTranslation("message.mynukeopenmining.item_tier", t)
                          : new TextComponentTranslation("message.mynukeopenmining.item_unsupported")));
            return;
        }

        if (sub.equals("balance")) {
            UUID id;
            String name;
            if (args.length >= 2) {
                GameProfile p = CoinData.resolve(args[1]);
                if (p == null) throw new CommandException("command.mynukeopenmining.player_not_found", args[1]);
                id = p.getId();
                name = p.getName();
            } else if (sender instanceof EntityPlayer) {
                id = ((EntityPlayer) sender).getUniqueID();
                name = sender.getName();
            } else {
                throw new WrongUsageException(getUsage(sender));
            }
            sender.sendMessage(new TextComponentTranslation("message.mynukeopenmining.balance", name, CoinData.fmt(d.getBalance(id))));
            return;
        }

        if (!sender.canUseCommand(2, getName())) throw new CommandException("commands.generic.permission");
        if (args.length < 3 || !Arrays.asList("give", "take", "set").contains(sub)) {
            throw new WrongUsageException(getUsage(sender));
        }
        GameProfile p = CoinData.resolve(args[1]);
        if (p == null) throw new CommandException("command.mynukeopenmining.player_not_found", args[1]);
        long amount = Math.round(parseDouble(args[2], 0) * CoinData.UNIT);
        switch (sub) {
            case "give":
                d.add(p.getId(), p.getName(), amount);
                break;
            case "take":
                d.add(p.getId(), p.getName(), -amount);
                break;
            default:
                d.set(p.getId(), p.getName(), amount);
        }
        sender.sendMessage(new TextComponentTranslation("message.mynukeopenmining.balance", p.getName(), CoinData.fmt(d.getBalance(p.getId()))));
    }

    @Override
    public List<String> getTabCompletions(MinecraftServer server, ICommandSender sender, String[] args, @Nullable BlockPos pos) {
        if (args.length == 1) return getListOfStringsMatchingLastWord(args, "balance", "give", "take", "set", "item");
        if (args.length == 2 && !args[0].equalsIgnoreCase("item")) {
            return getListOfStringsMatchingLastWord(args, server.getOnlinePlayerNames());
        }
        return Collections.emptyList();
    }
}
