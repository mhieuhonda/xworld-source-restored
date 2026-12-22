package uniffi.yttrium;

import com.sun.jna.Library;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\n\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0005H&J\b\u0010\b\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Luniffi/yttrium/IntegrityCheckingUniffiLib;", "Lcom/sun/jna/Library;", "ffi_yttrium_uniffi_contract_version", "", "uniffi_yttrium_checksum_constructor_erc6492client_new", "", "uniffi_yttrium_checksum_func_funding_metadata_to_amount", "uniffi_yttrium_checksum_func_funding_metadata_to_bridging_fee_amount", "uniffi_yttrium_checksum_method_erc6492client_verify_signature", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface IntegrityCheckingUniffiLib extends Library {
    int ffi_yttrium_uniffi_contract_version();

    short uniffi_yttrium_checksum_constructor_erc6492client_new();

    short uniffi_yttrium_checksum_func_funding_metadata_to_amount();

    short uniffi_yttrium_checksum_func_funding_metadata_to_bridging_fee_amount();

    short uniffi_yttrium_checksum_method_erc6492client_verify_signature();
}
