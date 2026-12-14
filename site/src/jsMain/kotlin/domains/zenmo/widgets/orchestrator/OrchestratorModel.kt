package energy.lux.frontend.domains.zenmo.widgets.orchestrator

/**
 * Models this site runs on the LUX Orchestrator, as listed in the orchestrator's models.yaml.
 * zenmo-permissions has the same list and decides who may run them.
 *
 * @param modelId The model's container image
 * @param versionId The image tag. Usually the latest build of the model's main branch.
 */
enum class OrchestratorModel(
    val modelId: String,
    val versionId: String = "main-latest",
) {
    EMPOWERED_HENGSTDAL("empowered_hengstdal"),
    EMPOWERED_AFRIKAANDERBUURT_MIDDEN("empowered_afrikaanderbuurt_midden"),
    FASTNED("ghcr.io/zenmo/fastned"),
    FOODVALLEY("ghcr.io/zenmo/foodvalley"),
    HARSELAAR_ZUID("ghcr.io/zenmo/harselaar-zuid"),
    HEAT4BUILDINGS("ghcr.io/zenmo/heat4buildings"),
    JOULE4JOULE("ghcr.io/zenmo/joule4joule"),
    GENIUS("ghcr.io/zenmo/genius"),
    THREE_BO("ghcr.io/zenmo/3bo"),
    DRECHTSTEDEN("drechtsteden_res"),
    ALBLASSERDAM("alblasserdam"),
    DORDRECHT("dordrecht"),
    HARDINXVELD_GIESSENDAM("hardinxveld_giessendam"),
    HENDRIK_IDO_AMBACHT("hendrik_ido_ambacht"),
    PAPENDRECHT("papendrecht"),
    SLIEDRECHT("sliedrecht"),
    ZWIJNDRECHT("zwijndrecht"),
    OSS_ELZENBURG_DE_GEER("oss_elzenburg_de_geer"),
    OSS_VORSTENGRAFDONK("oss_vorstengrafdonk"),
    OSS_MOLENEIND("oss_moleneind"),
    OSS_EUTERPEPARK("oss_euterpepark"),
}
