package module;

public class ModuleParser {
    public static Module parse(String data) {
        if (data == null || !data.startsWith("Module{") || !data.endsWith("}"))
            throw new IllegalArgumentException("Invalid module data");

        try {
            String content = data.substring(7, data.length() - 1);

            int typeStart = content.indexOf(", type='");
            int nameStart = content.indexOf(", name='");
            int stateStart = content.indexOf("', state=");
            int efficiencyStart = content.indexOf(", efficiency=");
            int durabilityStart = content.indexOf(", durability=");
            int energyStart = content.indexOf(", energy=");

            int id = Integer.parseInt(content.substring(3, typeStart));

            String type = content.substring(typeStart + 8, nameStart);
            String name = content.substring(nameStart + 8, stateStart);

            ModuleState state = ModuleState.valueOf(content.substring(stateStart + 9, efficiencyStart));

            int efficiency = Integer.parseInt(content.substring(efficiencyStart + 13, durabilityStart));

            String[] durability = content.substring(durabilityStart + 13)
                    .split(", energy=")[0].split("/");
            int currentDurability = Integer.parseInt(durability[0]);
            int maxDurability = Integer.parseInt(durability[1]);

            String[] energy = content.substring(energyStart + 9).split("/");
            int currentEnergy = Integer.parseInt(energy[0]);
            int capacity = Integer.parseInt(energy[1]);

            Module module = getModule(type, id);
            module.setName(name);
            module.setState(state);
            module.changeEfficiency(efficiency - module.getEfficiency());
            module.restoreDurability(currentDurability, maxDurability);
            module.getCapacity().setValue(capacity);
            module.addEnergy(currentEnergy);

            return module;

        }
        catch (RuntimeException e) {
            throw new IllegalArgumentException("Cannot parse module: " + data, e);
        }
    }

    private static Module getModule(String type, int id) {
        Module module = switch (type) {
            case "EnergyModule" -> new module.types.energyRelated.EnergyModule();
            case "ReactorModule" -> new module.types.energyRelated.impl.ReactorModule();
            case "SolarModule" -> new module.types.energyRelated.impl.SolarModule();
            case "ResearchModule" -> new module.types.research.ResearchModule();
            case "BiologyLab" -> new module.types.research.impl.BiologyLab();
            case "PhysicsLab" -> new module.types.research.impl.PhysicsLab();
            case "ResidentialModule" -> new module.types.residential.ResidentialModule();
            case "CrewCabin" -> new module.types.residential.impl.CrewCabin();
            case "MedicalCabin" -> new module.types.residential.impl.MedicalCabin();
            default -> throw new IllegalArgumentException("Unknown module type: " + type);
        };

        module.restoreId(id);
        return module;
    }
}