package io.github.Albaniel7th.setedit.adapters;

import androidx.fragment.app.FragmentActivity;

import io.github.Albaniel7th.setedit.SettingsType;
import io.github.Albaniel7th.setedit.TableTypeInt;

public class AdapterProvider {
    private final FragmentActivity context;

    public AdapterProvider(FragmentActivity context) {
        this.context = context;
    }

    public AbsRecyclerAdapter getRecyclerAdapter(@TableTypeInt int position) {
        switch (position) {
            case TableTypeInt.TABLE_SYSTEM:
                return new SettingsRecyclerAdapter(context, SettingsType.SYSTEM_SETTINGS);
            case TableTypeInt.TABLE_SECURE:
                return new SettingsRecyclerAdapter(context, SettingsType.SECURE_SETTINGS);
            case TableTypeInt.TABLE_GLOBAL:
                return new SettingsRecyclerAdapter(context, SettingsType.GLOBAL_SETTINGS);
            case TableTypeInt.TABLE_PROPERTIES:
                return new AndroidPropertiesRecyclerAdapter(context);
            case TableTypeInt.TABLE_JAVA:
                return new JavaPropertiesRecyclerAdapter(context);
            case TableTypeInt.TABLE_ENV:
                return new LinuxEnvironmentsRecyclerAdapter(context);
            case TableTypeInt.TABLE_BOOT:
                return new BootItemsRecyclerAdapter(context);
            case TableTypeInt.TABLE_SHORTCUTS:
                return new ShortcutsRecyclerAdapter(context);
            default:
                throw new IllegalArgumentException("Invalid position " + position);
        }
    }
}
