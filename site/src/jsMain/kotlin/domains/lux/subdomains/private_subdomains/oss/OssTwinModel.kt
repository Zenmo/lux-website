package energy.lux.frontend.domains.lux.subdomains.private_subdomains.oss

import energy.lux.frontend.core.models.PageComponent
import energy.lux.frontend.core.models.Route
import energy.lux.frontend.core.models.RoutedMenuItem
import energy.lux.frontend.core.models.asNavLinkPath
import energy.lux.frontend.core.services.localization.LocalizedText
import energy.lux.frontend.core.services.localization.localizedUrl
import energy.lux.frontend.domains.lux.core.PrivateTwinModel
import energy.lux.frontend.domains.lux.core.TwinModelCard
import energy.lux.frontend.domains.lux.core.model.subdomain.PrivateSubdomainModel
import energy.lux.frontend.domains.lux.pages.application_fields.ApplicationArea
import energy.lux.frontend.domains.lux.pages.application_fields.LuxApplicationArea
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.oss.pages.ElzenburgDeGeer
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.oss.pages.Euterpepark
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.oss.pages.Moleneind
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.oss.pages.VorstenGrafDonk
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModel
import kotlin.uuid.Uuid

private val ossDomain = PrivateSubdomainModel.OSS.fullDomain

data class OssTwinModel(
    override val label: LocalizedText,
    override val path: String = label.en.asNavLinkPath(),
    override val url: String = localizedUrl(ossDomain, path),
    override val imageUrl: String,
    override val modelId: Uuid = Uuid.NIL,
    override val applicationArea: ApplicationArea = LuxApplicationArea.LUX_ENERGY_HUB,
    override val entryPoint: String,
    override val pageComponent: PageComponent,
    val orchestratorModel: OrchestratorModel,
) : Route, TwinModelCard, PrivateTwinModel

val elzenburgDeGeer =
    OssTwinModel(
        label = LocalizedText("Elzenburg-De Geer"),
        imageUrl = "/lux/images/oss/elzenburgDeGeer.jpeg",
        entryPoint = "oss/elzenburgDeGeer",
        modelId = Uuid.parse("8ca125d4-cc2c-4cbe-896a-6b49dd87016b"),
        pageComponent = { ElzenburgDeGeer() },
        orchestratorModel = OrchestratorModel.OSS_ELZENBURG_DE_GEER,
    )
val vorstenGrafDonk =
    OssTwinModel(
        label = LocalizedText("Vorstengrafdonk"),
        imageUrl = "/lux/images/oss/vorstengrafdonk.jpeg",
        entryPoint = "oss/vorstengrafdonk",
        modelId = Uuid.parse("5a23c46b-089b-4095-9364-083d6411e574"),
        pageComponent = { VorstenGrafDonk() },
        orchestratorModel = OrchestratorModel.OSS_VORSTENGRAFDONK,
    )
val moleneind =
    OssTwinModel(
        label = LocalizedText("Moleneind"),
        imageUrl = "/lux/images/oss/moleneind.jpeg",
        entryPoint = "oss/moleneind",
        modelId = Uuid.parse("1b64c592-79b3-48dc-a10d-7b41136c2d71"),
        pageComponent = { Moleneind() },
        orchestratorModel = OrchestratorModel.OSS_MOLENEIND,
    )
val euterpepark =
    OssTwinModel(
        label = LocalizedText("Euterpepark"),
        imageUrl = "/lux/images/oss/euterpepark.png",
        entryPoint = "oss/euterpepark",
        modelId = Uuid.parse("439273b0-2e18-49f3-8abb-562abed0893d"),
        pageComponent = { Euterpepark() },
        orchestratorModel = OrchestratorModel.OSS_EUTERPEPARK,
    )


fun OssTwinModel.asRoute() =
    RoutedMenuItem(
        label = label,
        path = path,
        url = url,
        pageComponent = pageComponent,
    )


fun List<OssTwinModel>.asRoutes(): List<RoutedMenuItem> =
    this.map { it.asRoute() }

val ossTwinModels = listOf(
    elzenburgDeGeer,
    vorstenGrafDonk,
    moleneind,
    euterpepark
)