package com.spire.presentation.packages;

public class sprlhb extends sprcza {
   private sprmpa spr_u00B6_;
   private sprkqa spr_u201C_;
   private sprxta[] spr_u2018_;
   private sprxta spr_u2020_;
   private String spr_u2026_;
   private int spr_u203C_;
   private sprjta spr_u201D_;
   private int spr_u2031_;

   public sprxta spr_u2242__u2042_/* $VF was: spr≂⁂ */() {
      return this.spr_u2020_;
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u203C_;
   }

   public sprxta[] spr_u2542__u2046_/* $VF was: spr╂⁆ */() {
      return this.spr_u2018_;
   }

   public sprjta spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return this.spr_u201D_;
   }

   public sprmpa spr_u2580__u2020_/* $VF was: spr▀† */() {
      return this.spr_u00B6_;
   }

   public int spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return this.spr_u2031_;
   }

   public sprkqa spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u201C_;
   }

   public sprlhb(String s, int i, int j, sprmpa sprmpa, sprxta sprxta, sprkqa sprkqa, sprjta sprjta, sprxta[] asprxta, sprfcb sprfcb) {
      super(true, sprfcb);
      this.spr_u2026_ = s;
      this.spr_u203C_ = i;
      this.spr_u2031_ = j;
      this.spr_u00B6_ = sprmpa;
      this.spr_u2020_ = sprxta;
      this.spr_u201C_ = sprkqa;
      this.spr_u201D_ = sprjta;
      this.spr_u2018_ = asprxta;
   }

   public String spr_u00AE__u2042_/* $VF was: spr®⁂ */() {
      return this.spr_u2026_;
   }

   public sprlhb(String s, int i, int j, byte[] abyte, byte[] abyte1, byte[] abyte2, byte[] abyte3, byte[][] abyte4, sprfcb sprfcb) {
      super(true, sprfcb);
      this.spr_u2026_ = s;
      this.spr_u203C_ = i;
      this.spr_u2031_ = j;
      this.spr_u00B6_ = new sprmpa(abyte);
      this.spr_u2020_ = new sprxta(this.spr_u00B6_, abyte1);
      this.spr_u201C_ = new sprkqa(abyte2);
      this.spr_u201D_ = new sprjta(abyte3);
      sprxta[] asprxta1 = new sprxta[abyte4.length];
      boolean flag = true;
      this.spr_u2018_ = asprxta1;

      int k;
      for (int i1 = k = 0; i1 < abyte4.length; i1 = k) {
         sprxta[] asprxta = this.spr_u2018_;
         int l = k;
         sprxta sprxta = new sprxta(this.spr_u00B6_, abyte4[k]);
         k++;
         asprxta[l] = sprxta;
      }
   }

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u2020_.spr_u2528_/* $VF was: spr┨ */();
   }
}
