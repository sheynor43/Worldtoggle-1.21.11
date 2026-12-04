package me.sheynor.worldtoggle;

final class Messages {
    private Messages() {}

    private static boolean en() {
        return Config.english();
    }

    static String name(Gate.Dim dim) {
        if (en()) {
            return dim == Gate.Dim.NETHER ? "Nether" : "End";
        }
        return dim == Gate.Dim.NETHER ? "Незер" : "Энд";
    }

    static String state(boolean enabled) {
        if (en()) {
            return enabled ? "enabled" : "disabled";
        }
        return enabled ? "включен" : "выключен";
    }

    static String changed(Gate.Dim dim, boolean enabled) {
        return name(dim) + " " + state(enabled) + ".";
    }

    static String status(Gate gate) {
        return name(Gate.Dim.NETHER) + ": " + state(gate.isEnabled(Gate.Dim.NETHER)) + ", "
                + name(Gate.Dim.END) + ": " + state(gate.isEnabled(Gate.Dim.END));
    }

    static String blocked(Gate.Dim dim) {
        return en() ? "The " + name(dim) + " is disabled right now." : name(dim) + " сейчас отключен.";
    }

    static String elytraRemoved() {
        return en() ? "Elytra are not allowed in the End: moved to your inventory."
                : "С тебя сняты элитры: в Энде они запрещены.";
    }

    static String elytraDropped() {
        return en() ? "Elytra are not allowed in the End. Your inventory was full, so they were dropped."
                : "Элитры в Энде запрещены. В инвентаре не было места, они выброшены на землю.";
    }
}
