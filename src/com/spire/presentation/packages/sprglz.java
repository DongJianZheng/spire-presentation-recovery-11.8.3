package com.spire.presentation.packages;

public class sprglz extends sprzmz {
   public static String spr_u2020_ = "circle";
   public static String spr_u2026_ = "urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0";
   public static sprgnz spr_u203C_;
   public sprzjz spr_u201D_ = new sprzjz();
   public sprdlz spr_u2031_ = new sprdlz();

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "full";
      astring[1] = "section";
      astring[2] = "cut";
      astring[3] = "arc";
      spr_u203C_ = new sprgnz(astring);
   }

   public void spr_u233A__u25A0_/* $VF was: spr⌺■ */(double d0) {
      this.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("cy", spr_u2026_, d0);
   }

   public double spr_u253B__u253E_/* $VF was: spr┻┾ */() {
      return this.spr_u2023__u253B_/* $VF was: spr‣┻ */("cy", spr_u2026_, -1.0);
   }

   public void spr_u2158__u2595_/* $VF was: spr⅘▕ */(sprwfz sprwfz) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u203C_, "kind", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), sprwfz.spr_u2540_/* $VF was: spr╀ */());
   }

   public void spr_u2579__u2547_/* $VF was: spr╹╇ */(double d0) {
      this.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("r", spr_u2026_, d0);
   }

   @Override
   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() {
      this.spr_u201D_.spr_u251A__u2591_/* $VF was: spr┚░ */(this);
      this.spr_u2031_.spr_u251A__u2591_/* $VF was: spr┚░ */(this);
      super.spr_u254B__u253A_/* $VF was: spr╋┺ */();
   }

   public double spr_u2242__u232E_/* $VF was: spr≂⌮ */() {
      return this.spr_u2023__u253B_/* $VF was: spr‣┻ */("r", spr_u2026_, -1.0);
   }

   public double spr_u2447__u253E_/* $VF was: spr⑇┾ */() {
      return this.spr_u2023__u253B_/* $VF was: spr‣┻ */("cx", spr_u2026_, -1.0);
   }

   public double spr_u00A9__u250B_/* $VF was: spr©┋ */() {
      return this.spr_u3027__u2590_/* $VF was: spr〧▐ */("start-angle", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), Double.NaN);
   }

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      super.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u201D_ = new sprzjz(this);
      this.spr_u2031_ = new sprdlz(this);
   }

   public sprglz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public sprzjz spr_u222D__u2593_/* $VF was: spr∭▓ */() {
      return this.spr_u201D_;
   }

   public sprwfz spr_u258A__u251B_/* $VF was: spr▊┛ */() {
      return sprwfz.spr_u232B__u2594_/* $VF was: spr⌫▔ */(
         this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u203C_, "kind", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), sprwfz.spr_u203C_.spr_u2540_/* $VF was: spr╀ */())
      );
   }

   public void spr_u203B__u2595_/* $VF was: spr※▕ */(double d0) {
      this.spr_u3180__u2591_/* $VF was: sprㆀ░ */("end-angle", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), d0);
   }

   public void spr_u2551__u2595_/* $VF was: spr║▕ */(double d0) {
      this.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("cx", spr_u2026_, d0);
   }

   public double spr_u2013__u253E_/* $VF was: spr–┾ */() {
      return this.spr_u3027__u2590_/* $VF was: spr〧▐ */("end-angle", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), Double.NaN);
   }

   public sprdlz spr_u2514__u2544_/* $VF was: spr└╄ */() {
      return this.spr_u2031_;
   }

   public void spr_u252E__u2593_/* $VF was: spr┮▓ */(sprdlz sprdlz) {
      this.spr_u2031_ = sprdlz;
   }

   public void spr_u2594__u250A_/* $VF was: spr▔┊ */(double d0) {
      this.spr_u3180__u2591_/* $VF was: sprㆀ░ */("start-angle", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), d0);
   }

   public void spr_u25D1__u2592_/* $VF was: spr◑▒ */(sprzjz sprzjz) {
      this.spr_u201D_ = sprzjz;
   }
}
