package com.spire.presentation.packages;

import java.io.IOException;

public final class sprpxc {
   private sprpxc(int value, String name) {
      this.spr_u00B6_ = value & 0xFFFF;
      this.spr_u203C_ = name;
   }

   private int spr_u00B6_;
   public static final sprpxc spr_u201C_ = new sprpxc(771, sprygn.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u0006$jFdE"));
   public static final sprpxc spr_u2018_ = new sprpxc(769, sprygn.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u0006$jFdG"));
   public static final sprpxc spr_u2020_ = new sprpxc(768, sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\n.yQwR"));
   public static final sprpxc spr_u2026_ = new sprpxc(770, sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u00151ySwS"));
   private String spr_u203C_;
   public static final sprpxc spr_u201D_ = new sprpxc(65277, sprygn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e#\u0006$jFdE"));
   public static final sprpxc spr_u2031_ = new sprpxc(65279, sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d6\u00151ySwR"));

   @Override
   public boolean equals(Object object) {
      return this == object || object instanceof sprpxc && this.spr_u2595__uFE34_/* $VF was: spr▕︴ */((sprpxc)object);
   }

   public int spr_u2476__uFE34_/* $VF was: spr⑶︴ */() {
      return this.spr_u00B6_ >> 8;
   }

   public static sprpxc spr_u21AE__u2013_/* $VF was: spr↮– */(int i, int j) throws IOException {
      switch (i) {
         case 3:

            switch (j) {
               case 0:

                  return spr_u2020_;
               case 1:
                  return spr_u2018_;
               case 2:
                  return spr_u2026_;
               case 3:
                  return spr_u201C_;
               default:
                  return spr_u250F__uFE34_/* $VF was: spr┏︴ */(i, j, "TLS");
            }
         case 254:
            switch (j) {
               case 253:

                  return spr_u201D_;
               case 254:
                  throw new spryad((short)47);
               case 255:
                  return spr_u2031_;
               default:
                  return spr_u250F__uFE34_/* $VF was: spr┏︴ */(i, j, sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d6\u00151"));
            }
         default:
            throw new spryad((short)47);
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u00B6_;
   }

   public boolean spr_u2154__uFE34_/* $VF was: spr⅔︴ */() {
      return this == spr_u2020_;
   }

   public boolean spr_u2584__uFE34_/* $VF was: spr▄︴ */() {
      return this.spr_u2476__uFE34_/* $VF was: spr⑶︴ */() == 3;
   }

   public int spr_u2543__uFE3B_/* $VF was: spr╃︻ */() {
      return this.spr_u00B6_;
   }

   public boolean spr_u322D__u20DF__uFE34_/* $VF was: spr㈭⃟︴ */() {
      return this.spr_u2476__uFE34_/* $VF was: spr⑶︴ */() == 254;
   }

   public int spr_u25A2__uFE34_/* $VF was: spr▢︴ */() {
      return this.spr_u00B6_ & 0xFF;
   }

   public boolean spr_u2595__uFE34_/* $VF was: spr▕︴ */(sprpxc sprpxc) {
      return sprpxc != null && this.spr_u00B6_ == sprpxc.spr_u00B6_;
   }

   public boolean spr_u2521__uFE3B_/* $VF was: spr┡︻ */(sprpxc sprpxc) {
      if (this.spr_u2476__uFE34_/* $VF was: spr⑶︴ */() != sprpxc.spr_u2476__uFE34_/* $VF was: spr⑶︴ */()) {
         return false;
      }

      int i = sprpxc.spr_u25A2__uFE34_/* $VF was: spr▢︴ */() - this.spr_u25A2__uFE34_/* $VF was: spr▢︴ */();
      return this.spr_u322D__u20DF__uFE34_/* $VF was: spr㈭⃟︴ */() ? i > 0 : i < 0;
   }

   public sprpxc spr_u2588__uFE34_/* $VF was: spr█︴ */() {
      if (!this.spr_u322D__u20DF__uFE34_/* $VF was: spr㈭⃟︴ */()) {
         return this;
      } else {
         return this == spr_u2031_ ? spr_u2026_ : spr_u201C_;
      }
   }

   @Override
   public String toString() {
      return this.spr_u203C_;
   }

   public boolean spr_u2514__uFE3B_/* $VF was: spr└︻ */(sprpxc sprpxc) {
      if (this.spr_u2476__uFE34_/* $VF was: spr⑶︴ */() != sprpxc.spr_u2476__uFE34_/* $VF was: spr⑶︴ */()) {
         return false;
      }

      int i = sprpxc.spr_u25A2__uFE34_/* $VF was: spr▢︴ */() - this.spr_u25A2__uFE34_/* $VF was: spr▢︴ */();
      return this.spr_u322D__u20DF__uFE34_/* $VF was: spr㈭⃟︴ */() ? i <= 0 : i >= 0;
   }

   private static sprpxc spr_u250F__uFE34_(int arg0, int arg1, String arg2) throws IOException {
      sprzsc.spr_u2018__uFE34_(arg0);
      sprzsc.spr_u2018__uFE34_(arg1);
      int var3 = arg0 << 8 | arg1;
      String var4 = sprywa.spr_u2543__u201D_(Integer.toHexString(65536 | var3).substring(1));
      return new sprpxc(var3, arg2 + sprygn.spr_u2156__u201C_("Wz\u000f") + var4);
   }
}
