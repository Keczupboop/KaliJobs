package net.kali.kaliJobs.Utils;

import net.kali.kaliJobs.Data.Requirement.ConfigValue;
import net.kali.kaliJobs.Data.Requirement.IntValue;
import net.kali.kaliJobs.Data.Requirement.RequirementRecord;
import net.kali.kaliJobs.Data.Requirement.StringValue;
import net.kali.kaliJobs.Managers.CVManager;

import java.util.UUID;

public class RequirementsUtils {
    public static boolean parseRequirement(RequirementRecord requirement, UUID uuid) {
        int leftInt = getIntValue(requirement.left(), uuid);
        int rightInt = getIntValue(requirement.right(), uuid);

        return requirement.operator().test(leftInt, rightInt);
    }

    private static Integer getIntValue(ConfigValue configValue, UUID uuid) {
        if (configValue instanceof StringValue) {
            return CVManager.get(uuid, ((StringValue) configValue).value());
        }
        else
            return ((IntValue) configValue).value();
    }
}
