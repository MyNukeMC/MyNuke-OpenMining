package ru.mynuke.openmining;

import com.mojang.authlib.GameProfile;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;

import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** /mycoin [balance [игрок]] | give|take|set <игрок> <сумма>  (give/take/set — только для операторов). */
public class CommandMyCoin extends CommandBase {
    @Override
    public String getName() {
        return "mycoin";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return "/mycoin [balance [игрок]] | /mycoin <give|take|set> <игрок> <сумма>";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        CoinData d = CoinData.get();
        if (d == null) throw new CommandException("Данные недоступны");
        String sub = args.length == 0 ? "balance" : args[0].toLowerCase();

        if (sub.equals("balance")) {
            java.util.UUID id;
            String name;
            if (args.length >= 2) {
                GameProfile p = CoinData.resolve(args[1]);
                if (p == null) throw new CommandException("Игрок не найден: " + args[1]);
                id = p.getId();
                name = p.getName();
            } else if (sender instanceof EntityPlayer) {
                id = ((EntityPlayer) sender).getUniqueID();
                name = sender.getName();
            } else {
                throw new WrongUsageException(getUsage(sender));
            }
            sender.sendMessage(new TextComponentString(name + ": " + CoinData.fmt(d.getBalance(id)) + " MyCoin"));
            return;
        }

        if (!sender.canUseCommand(2, getName())) throw new CommandException("commands.generic.permission");
        if (args.length < 3 || !Arrays.asList("give", "take", "set").contains(sub)) {
            throw new WrongUsageException(getUsage(sender));
        }
        GameProfile p = CoinData.resolve(args[1]);
        if (p == null) throw new CommandException("Игрок не найден: " + args[1]);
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
        sender.sendMessage(new TextComponentString(p.getName() + ": " + CoinData.fmt(d.getBalance(p.getId())) + " MyCoin"));
    }

    @Override
    public List<String> getTabCompletions(MinecraftServer server, ICommandSender sender, String[] args, @Nullable BlockPos pos) {
        if (args.length == 1) return getListOfStringsMatchingLastWord(args, "balance", "give", "take", "set");
        if (args.length == 2) return getListOfStringsMatchingLastWord(args, server.getOnlinePlayerNames());
        return Collections.emptyList();
    }
}
