package net.kali.kaliJobs.FancyNPCs;

public sealed interface DialogAction permits DialogAction.Message, DialogAction.OpenGui {
    record Message(String text) implements DialogAction {}
    record OpenGui() implements DialogAction {}
}
