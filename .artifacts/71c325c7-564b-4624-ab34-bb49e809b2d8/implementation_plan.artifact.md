# Refactor AddressComponent.kt into Modular Composable Files

Refactor the monolithic [AddressComponent.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/src/main/java/com/example/designsystem/components/address/AddressComponent.kt) (425+ lines) into clean, focused, single-responsibility files inside `com/example/designsystem/components/address/`, following the architectural pattern used in `:designsystem` (e.g., `fileuploader/`).

## User Review Required

> [!IMPORTANT]
> This refactoring is purely structural. No public APIs, state contracts (`AddressFormState`), intents (`AddressFormIntent`), or behavior will change. All existing tests and usages will continue to work seamlessly.

## Proposed Changes

### Design System Component Package (`com/example/designsystem/components/address`)

Split [AddressComponent.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/src/main/java/com/example/designsystem/components/address/AddressComponent.kt) into the following modular files:

#### [MODIFY] / [DELETE] [AddressComponent.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/src/main/java/com/example/designsystem/components/address/AddressComponent.kt)
- Will be replaced by individual component files or kept as the main entry point `AddressFormComponent.kt`.
- Let's create `AddressFormComponent.kt` as the main container and delete `AddressComponent.kt`.

#### [NEW] [AddressFormComponent.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/src/main/java/com/example/designsystem/components/address/AddressFormComponent.kt)
- Main stateless form coordinator composable.

#### [NEW] [CepField.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/src/main/java/com/example/designsystem/components/address/CepField.kt)
- CEP text field component with error validation, clear icon, and "Not know CEP" action link.

#### [NEW] [StreetField.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/src/main/java/com/example/designsystem/components/address/StreetField.kt)
- Street (Rua) text field component with error validation and clear icon.

#### [NEW] [NeighborhoodField.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/src/main/java/com/example/designsystem/components/address/NeighborhoodField.kt)
- Neighborhood (Bairro) text field component with error validation and clear icon.

#### [NEW] [NumberField.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/src/main/java/com/example/designsystem/components/address/NumberField.kt)
- Number text field component, error validation, clear icon, and "Without number" checkbox.

#### [NEW] [ComplementField.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/src/main/java/com/example/designsystem/components/address/ComplementField.kt)
- Complement (Complemento) optional text field component with clear icon.

#### [NEW] [AddressPreviewCard.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/src/main/java/com/example/designsystem/components/address/AddressPreviewCard.kt)
- Address preview card showing formatted address text.

#### [NEW] [AddressWebViewDialog.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/src/main/java/com/example/designsystem/components/address/AddressWebViewDialog.kt)
- Dialog containing WebView for CEP search.

#### [NEW] [AddressShimmer.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/src/main/java/com/example/designsystem/components/address/AddressShimmer.kt)
- Shimmer placeholder and infinite shimmer transition brush.

## Verification Plan

### Automated Tests
- Run `:designsystem:assembleDebug` and project build to verify compilation.
- Run any available UI/unit tests across modules.
