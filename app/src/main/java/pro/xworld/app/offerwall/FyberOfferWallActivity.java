package pro.xworld.app.offerwall;

/* JADX INFO: loaded from: classes7.dex */
public class FyberOfferWallActivity extends OfferWallActivity {
    @Override // pro.xworld.app.offerwall.OfferWallActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        dismissProgressDialog();
    }

    @Override // pro.xworld.app.offerwall.OfferWallActivity
    public void show(String str) {
    }
}
