package energy.lux.frontend.domains.lux.core.model.subdomain

import energy.lux.frontend.core.services.localization.LocalizedText
import energy.lux.frontend.domains.lux.core.PrivateTwinModel
import energy.lux.frontend.domains.lux.pages.application_fields.LuxApplicationArea
import kotlin.uuid.Uuid


enum class PrivateSubdomainModel(
    override val subdomain: String,
    override val label: LocalizedText,
    override val applicationArea: LuxApplicationArea,
    override val imageUrl: String,
    override val entryPoint: String,
    override val modelId: Uuid = Uuid.NIL,
) : SubdomainTwinModel, PrivateTwinModel {
    DRECHTSTEDEN(
        subdomain = "drechtsteden",
        label = LocalizedText(nl = "Drechtsteden"),
        imageUrl = "/lux/images/model_thumbnails/drechtsteden-rivier.jpg",
        entryPoint = "drechtsteden",
        applicationArea = LuxApplicationArea.LUX_REGION
    ),
    GENIUS(
        subdomain = "genius",
        label = LocalizedText(nl = "GENIUS"),
        imageUrl = "/lux/images/model_thumbnails/GENIUS5.jpg",
        entryPoint = "genius",
        modelId = Uuid.parse("42e7ad8d-102f-4a32-808c-65bdd646a52a"),
        applicationArea = LuxApplicationArea.LUX_ENERGY_HUB
    ),
    HESSENPOORT(
        subdomain = "hessenpoort",
        label = LocalizedText(nl = "Hessenpoort"),
        imageUrl = "/lux/images/model_thumbnails/Hessenpoort2.jpg",
        entryPoint = "hessenpoort",
        modelId = Uuid.parse("ebade042-5518-4162-8eb5-f55439c67c64"),
        applicationArea = LuxApplicationArea.LUX_ENERGY_HUB
    ),
    KAS_ALS_ENERGIEBRON(
        subdomain = "kasalsenergiebron",
        label = LocalizedText(nl = "Kas Als Energiebron"),
        imageUrl = "/lux/images/model_thumbnails/kasalsenergiebron6.jpg",
        entryPoint = "kasalsenergiebron",
        modelId = Uuid.parse("7dfd7bdd-9882-4c58-bfc2-5aa6e5aac938"),
        applicationArea = LuxApplicationArea.LUX_ENERGY_HUB
    ),
    PREZERO(
        subdomain = "prezero",
        label = LocalizedText(nl = "PreZero"),
        imageUrl = "/lux/images/model_thumbnails/ModelThumbnailPreZero.png",
        entryPoint = "prezero",
        modelId = Uuid.parse("72d47601-ffb6-4b66-b7a1-81cb289c6f4e"),
        applicationArea = LuxApplicationArea.LUX_BUSINESS
    ),
    BORCHWERF(
        subdomain = "borchwerf",
        label = LocalizedText(nl = "Borchwerf"),
        imageUrl = "/lux/images/model_thumbnails/borchwerf.png",
        entryPoint = "borchwerf",
        modelId = Uuid.parse("0ef687d2-3227-47da-b9e1-5ea5751af17d"),
        applicationArea = LuxApplicationArea.LUX_ENERGY_HUB,
    ),
    DE_WIEKEN(
        subdomain = "dewieken",
        label = LocalizedText(nl = "De Wieken"),
        imageUrl = "/lux/images/model_thumbnails/dewieken.png",
        entryPoint = "dewieken",
        modelId = Uuid.parse("784ed110-8b2c-4bcf-be75-54f69d278ec6"),
        applicationArea = LuxApplicationArea.LUX_ENERGY_HUB,
    ),
    VAANPARK(
        subdomain = "vaanpark",
        label = LocalizedText(nl = "Vaanpark"),
        imageUrl = "/lux/images/model_thumbnails/vaanpark.png",
        entryPoint = "vaanpark",
        modelId = Uuid.parse("b72013ef-c6b4-4171-afef-754e547b723f"),
        applicationArea = LuxApplicationArea.LUX_ENERGY_HUB,
    ),
    BIJSTERHUIZEN(
        subdomain = "bijsterhuizen",
        label = LocalizedText(nl = "Bijsterhuizen"),
        imageUrl = "/lux/images/model_thumbnails/bijsterhuizen.png",
        entryPoint = "bijsterhuizen",
        modelId = Uuid.parse("66624cc5-eb5e-447e-82bf-9b0fa1bfcf7d"),
        applicationArea = LuxApplicationArea.LUX_ENERGY_HUB,
    ),
    OSS(
        subdomain = "oss",
        label = LocalizedText(nl = "Oss"),
        imageUrl = "/lux/images/model_thumbnails/oss.png",
        entryPoint = "oss",
        applicationArea = LuxApplicationArea.LUX_ENERGY_HUB,
    ),
    SLOTERDIJK(
        subdomain = "sloterdijk",
        label = LocalizedText(nl = "SloterdijkPoortNoord"),
        imageUrl = "/lux/images/model_thumbnails/sloterdijk.jpg",
        entryPoint = "sloterdijk",
        modelId = Uuid.parse("e83a3d26-06ef-4623-94dc-f9776bf89367"),
        applicationArea = LuxApplicationArea.LUX_ENERGY_HUB,
    ),
    BREDA_OOST(
        subdomain = "3bo",
        label = LocalizedText("3B-O"),
        imageUrl = "/lux/images/model_thumbnails/breda-oost.png",
        entryPoint = "breda_oost",
        modelId = Uuid.parse("c6c08529-f86c-4456-af10-703517bffe83"),
        applicationArea = LuxApplicationArea.LUX_ENERGY_HUB,
    ),
    PURE_ENERGIE(
        subdomain = "pureenergie",
        label = LocalizedText(nl = "PureEnergie"),
        imageUrl = "/lux/images/models/pureEnergie.png",
        entryPoint = "pure_energie",
        modelId = Uuid.parse("74a84d14-6351-499a-af7e-08d9064836cc"),
        applicationArea = LuxApplicationArea.LUX_ENERGY_HUB,
    ),
    FASTNED(
        subdomain = "fastned",
        label = LocalizedText(nl = "Fastned"),
        imageUrl = "/lux/images/model_thumbnails/fastned.jpeg",
        entryPoint = "fastned",
        applicationArea = LuxApplicationArea.LUX_BUSINESS,
    ),
    H4B(
        subdomain = "h4b",
        label = LocalizedText(nl = "Heat4Buildings"),
        imageUrl = "/lux/images/model_thumbnails/h4b.jpeg",
        entryPoint = "h4b",
        modelId = Uuid.NIL,
        applicationArea = LuxApplicationArea.LUX_ENERGY_HUB
    ),
    REGIOFOODVALLEY(
        subdomain = "regiofoodvalley",
        label = LocalizedText(nl = "RegioFoodValley"),
        imageUrl = "/lux/images/model_thumbnails/regiofoodvalley.jpg",
        entryPoint = "regiofoodvalley",
        modelId = Uuid.NIL,
        applicationArea = LuxApplicationArea.LUX_REGION
    ),
}
