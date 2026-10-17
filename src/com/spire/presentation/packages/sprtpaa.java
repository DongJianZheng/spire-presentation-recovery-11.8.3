package com.spire.presentation.packages;

public class sprtpaa {
   private int spr_u00AE_ = 65534;
   private sprlzia spr_u00A9_;
   private int spr_u2019_;
   public static sprlzia spr_u00B6_ = new sprlzia(
      sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u001b*j-\u001bY\u001cD\u001c,\u0017*\u0003X\u001eXlD\u0017Z\u0017^\u0003Y\u0016Y\u001e[l[m/\u0017(k")
   );
   private sprlzia spr_u201C_;
   private sprrsaa spr_u2018_;
   private sprrsaa spr_u2020_;
   private long spr_u2026_;
   private sprlzia spr_u203C_;
   public static sprlzia spr_u201D_ = new sprlzia(
      sprqlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("tk\u000b\u001f\nlwi\u001fmt\u001f\u000bt\u0003i\u0004a\u001f\u0018p`\u0003t\u0002a\u0002i\u0000\u001b\u0000npjv`")
   );
   private long spr_u2031_;

   public sprrsaa spr_u250E__u25A4_/* $VF was: spr┎▤ */() {
      return this.spr_u2018_;
   }

   public void spr_u2328__u25A5_/* $VF was: spr⌨▥ */(sprrsaa sprrsaa) {
      this.spr_u2018_ = sprrsaa;
   }

   public void spr_u222F__u25A5_/* $VF was: spr∯▥ */(sprrsaa sprrsaa) {
      this.spr_u2020_ = sprrsaa;
   }

   public sprtpaa(spreen spreen) throws Exception {
      sprujo a;
      this.spr_u00AE_ = (a = new sprujo(spreen)).spr_u201C__u2514_/* $VF was: spr“└ */();
      this.spr_u2019_ = a.spr_u201C__u2514_/* $VF was: spr“└ */();
      this.spr_u2026_ = a.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      this.spr_u00A9_ = new sprlzia(a.spr_u2046__u2514_/* $VF was: spr⁆└ */(16));
      this.spr_u2031_ = a.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      this.spr_u201C_ = new sprlzia(a.spr_u2046__u2514_/* $VF was: spr⁆└ */(16));
      long i = a.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      long ax = 0L;
      if ((this.spr_u2031_ & 4294967295L) == 2L) {
         this.spr_u203C_ = new sprlzia(a.spr_u2046__u2514_/* $VF was: spr⁆└ */(16));
         ax = a.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      }

      this.spr_u2020_ = new sprrsaa(spreen, i, 0);
      if ((this.spr_u2031_ & 4294967295L) == 2L) {
         try {
            this.spr_u2018_ = new sprrsaa(spreen, ax, 1);
            return;
         } catch (sprpvaa sprpvaa) {
            spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(sprpvaa);
            this.spr_u2018_ = null;
            this.spr_u2031_ = 1L;
         }
      }
   }

   public sprrsaa spr_u2523__u25A5_/* $VF was: spr┣▥ */() {
      return this.spr_u2020_;
   }

   public void spr_u2525__u25A4_/* $VF was: spr┥▤ */(long i) {
      this.spr_u2031_ = i;
   }

   public long spr_u252B__u25A5_/* $VF was: spr┫▥ */() {
      return this.spr_u2031_;
   }

   public sprrsaa spr_u2046__u25A4_/* $VF was: spr⁆▤ */() {
      if (this.spr_u2018_ != null) {
         return this.spr_u2018_;
      }

      this.spr_u2031_ = 2L;
      this.spr_u203C_ = new sprlzia(
         sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012J\\M\rJ\\\u001e\\\u0003[KPMD\u001fY\u001f\u000b\u0003P\u001dP\u0019D\u001eQ\u001eY\u001c\u000b\u001c\nHPO\fS")
      );
      this.spr_u2018_ = new sprrsaa();
      return this.spr_u2018_;
   }

   public static byte[] spr_u2545__u25A5_/* $VF was: spr╅▥ */(sprlzia sprlzia) throws Exception {
      sprpdja sprpdja = new sprpdja();
      sprfgja a;
      sprfgja sprfgjax = a = new sprfgja(sprpdja);
      a.spr_u251B__u2517_/* $VF was: spr┛┗ */(65534);
      a.spr_u251B__u2517_/* $VF was: spr┛┗ */(0);
      a.spr_u2121__u251A_/* $VF was: spr℡┚ */(131334L);
      a.spr_u2551__u2444_/* $VF was: spr║⑄ */(sprlzia.spr_u2026_.spr_u21C7_/* $VF was: spr⇇ */());
      a.spr_u2121__u251A_/* $VF was: spr℡┚ */(1L);
      a.spr_u2551__u2444_/* $VF was: spr║⑄ */(sprlzia.spr_u21C7_/* $VF was: spr⇇ */());
      sprfgjax.spr_u2121__u251A_/* $VF was: spr℡┚ */(sprpdja.spr_u25A6_/* $VF was: spr▦ */() + 4L);
      sprrsaa sprrsaa = new sprrsaa();
      sprrsaa.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u233B__u00A9_/* $VF was: spr⌻© */(2);
      sprrsaa.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u233B__u00A9_/* $VF was: spr⌻© */(0);
      a.spr_u2551__u2444_/* $VF was: spr║⑄ */(sprrsaa.spr_u244A__u2122_/* $VF was: spr⑊™ */());
      sprfgjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }

   public byte[] spr_u244A__u2122_/* $VF was: spr⑊™ */() throws Exception {
      sprpdja sprpdja = new sprpdja();
      sprfgja a = new sprfgja(sprpdja);
      a.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u00AE_);
      a.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u2019_);
      a.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2026_);
      a.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u00A9_.spr_u21C7_/* $VF was: spr⇇ */());
      a.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2031_);
      a.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u201C_.spr_u21C7_/* $VF was: spr⇇ */());
      long ax = (sprpdja.spr_u25A6_/* $VF was: spr▦ */() & 4294967295L) + 4L;
      if ((this.spr_u2031_ & 4294967295L) == 2L) {
         ax = (ax & 4294967295L) + 20L;
      }

      a.spr_u2121__u251A_/* $VF was: spr℡┚ */(ax);
      byte[] axx = this.spr_u2020_.spr_u244A__u2122_/* $VF was: spr⑊™ */();
      if ((this.spr_u2031_ & 4294967295L) == 2L) {
         a.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u203C_.spr_u21C7_/* $VF was: spr⇇ */());
         ax = (ax & 4294967295L) + (axx.length & 4294967295L);
         a.spr_u2121__u251A_/* $VF was: spr℡┚ */(ax);
      }

      a.spr_u2551__u2444_/* $VF was: spr║⑄ */(axx);
      if ((this.spr_u2031_ & 4294967295L) == 2L) {
         a.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2018_.spr_u244A__u2122_/* $VF was: spr⑊™ */());
      }

      a.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }
}
