package com.spire.presentation.packages;

import com.spire.presentation.data.table.DataColumn;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Set;

public class sprtpl implements sprjn, Serializable {
   private static final long spr_u203C_ = 20170722001L;
   private transient sprndm spr_u201D_;
   private transient sprhgm spr_u2031_;

   public sprtpl(byte[] abyte) throws IOException {
      this(spr_u233E__u203B_/* $VF was: spr⌾※ */(abyte));
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */();
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprtpl)) {
         return false;
      }

      sprtpl sprtpl = (sprtpl)object;
      return this.spr_u201D_.equals(sprtpl.spr_u201D_);
   }

   public boolean spr_u2536__u201D_/* $VF was: spr┶” */() {
      return this.spr_u2031_ != null;
   }

   public sprnbm spr_u2019__u203B_/* $VF was: spr’※ */() {
      return sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2019__u203B_/* $VF was: spr’※ */());
   }

   public sprddm spr_u2518__u203B_/* $VF was: spr┘※ */() {
      return this.spr_u201D_.spr_u2518__u203B_/* $VF was: spr┘※ */();
   }

   public sprrdm spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem sprlem) {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem) : null;
   }

   public boolean spr_u2510__u2500_/* $VF was: spr┐─ */(sprhk sprhk) throws sprunl {
      sprdzl sprdzlx;
      sprdzl sprdzlx__local58_14 = sprdzlx = this.spr_u201D_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */();
      sprccm sprccm = com.spire.presentation.packages.sprccm.spr_u2122__u222C_/* $VF was: spr™∬ */(sprdzlx__local58_14.spr_u25A1__u201D_/* $VF was: spr□” */());
      sprnfm sprnfm = com.spire.presentation.packages.sprnfm.spr_u2122__u222C_/* $VF was: spr™∬ */(sprdzlx__local58_14.spr_u25A1__u201D_/* $VF was: spr□” */());

      sprge sprge;
      try {
         OutputStream outputstream = (sprge = sprhk.spr_u2013__u00AC_/* $VF was: spr–¬ */(sprddm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprccm.spr_u201C_/* $VF was: spr“ */())))
            .spr_u233C_/* $VF was: spr⌼ */();
         sprszm sprszm = com.spire.presentation.packages.sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprdzlx__local58_14.spr_u201C_/* $VF was: spr“ */());
         sprrvm sprrvm = new sprrvm();

         int i;
         for (int j = i = 0; j != sprszm.spr_u2339_/* $VF was: spr⌹ */() - 1; j = ++i) {
            if (i != 2) {
               sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
            }
         }

         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprzxl.spr_u2529__u2476_/* $VF was: spr┩⑶ */(3, sprdzlx__local58_14.spr_u25A1__u201D_/* $VF was: spr□” */()));
         new sprcen(sprrvm).spr_u2512__u222D_/* $VF was: spr┒∭ */(outputstream, "DER");
         outputstream.close();
      } catch (Exception exception) {
         throw new sprunl(
            new StringBuilder()
               .insert(0, sprmqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("@XTTYS\u0015BZ\u0016EDZUPEF\u0016F_RXTB@DP\f\u0015"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return sprge.spr_u2519_/* $VF was: spr┙ */(sprnfm.spr_u2046_/* $VF was: spr⁆ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   public Date spr_u00A9_/* $VF was: spr© */() {
      return this.spr_u201D_.spr_u3180__u21A0_/* $VF was: sprㆀ↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u201D_.spr_u00AC_/* $VF was: spr¬ */().spr_u2540_/* $VF was: spr╀ */();
   }

   public Set spr_u2515__u2021_/* $VF was: spr┕‡ */() {
      return sprzxl.spr_u250A__u2476_/* $VF was: spr┊⑶ */(this.spr_u2031_);
   }

   /** @deprecated */
   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201D_.spr_u2546__u21AE_/* $VF was: spr╆↮ */();
   }

   public List spr_u322E__u20DE__u201D_/* $VF was: spr㈮⃞” */() {
      return sprzxl.spr_u258B__u222E_/* $VF was: spr▋∮ */(this.spr_u2031_);
   }

   public sprnbm spr_u2022_/* $VF was: spr• */() {
      return sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2022_/* $VF was: spr• */());
   }

   public boolean spr_u233C__u2327_/* $VF was: spr⌼⌧ */(sprhk sprhk) throws sprunl {
      sprdzl sprdzl;
      if (!sprzxl.spr_u222D__u233C_/* $VF was: spr∭⌼ */((sprdzl = this.spr_u201D_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */()).spr_u2046_/* $VF was: spr⁆ */(), this.spr_u201D_.spr_u2518__u203B_/* $VF was: spr┘※ */())) {
         throw new sprunl(
            DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0001\u0018\u0015\u001f\u0013\u0005\u0007\u0003\u0017Q\u001b\u001f\u0004\u0010\u001e\u0018\u0016Q_Q\u0013\u001d\u0015\u001e\u0000\u0018\u0006\u0019\u001fQ\u001b\u0015\u0017\u001f\u0006\u0018\u0014\u0018\u0017\u0003R\u001c\u001b\u0002\u001f\u0010\u0006\u0012\u001a"
            )
         );
      }

      sprge sprge;
      try {
         OutputStream outputstream = (sprge = sprhk.spr_u2013__u00AC_/* $VF was: spr–¬ */(sprdzl.spr_u2046_/* $VF was: spr⁆ */())).spr_u233C_/* $VF was: spr⌼ */();
         sprdzl.spr_u2512__u222D_/* $VF was: spr┒∭ */(outputstream, "DER");
         outputstream.close();
      } catch (Exception exception) {
         throw new sprunl(
            new StringBuilder()
               .insert(0, sprmqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("@XTTYS\u0015BZ\u0016EDZUPEF\u0016F_RXTB@DP\f\u0015"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return sprge.spr_u2519_/* $VF was: spr┙ */(this.spr_u2046_/* $VF was: spr⁆ */());
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_.hashCode();
   }

   public int spr_u2546__u21AE_/* $VF was: spr╆↮ */() {
      return this.spr_u201D_.spr_u2546__u21AE_/* $VF was: spr╆↮ */();
   }

   public sprtpl(sprndm sprndm) {
      this.spr_u2505__u2476_/* $VF was: spr┅⑶ */(sprndm);
   }

   public sprndm spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u201D_;
   }

   public Date spr_u2020_/* $VF was: spr† */() {
      return this.spr_u201D_.spr_u215C__u21A0_/* $VF was: spr⅜↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u201D_.spr_u2046_/* $VF was: spr⁆ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   public sprhgm spr_u25A1__u201D_/* $VF was: spr□” */() {
      return this.spr_u2031_;
   }

   public boolean spr_u2580__u21AE_/* $VF was: spr▀↮ */(Date date) {
      return !date.before(this.spr_u201D_.spr_u215C__u21A0_/* $VF was: spr⅜↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */())
         && !date.after(this.spr_u201D_.spr_u3180__u21A0_/* $VF was: sprㆀ↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */());
   }

   public sprvhm spr_u2503__u203B_/* $VF was: spr┃※ */() {
      return this.spr_u201D_.spr_u2503__u203B_/* $VF was: spr┃※ */();
   }

   public Set spr_uFEFF__u2014__u2021_/* $VF was: spr﻿—‡ */() {
      return sprzxl.spr_u258E__u2476_/* $VF was: spr▎⑶ */(this.spr_u2031_);
   }

   private static sprndm spr_u233E__u203B_(byte[] arg0) throws IOException {
      try {
         return sprndm.spr_u2531__u201C_(sprzxl.spr_u2102__u2476_(arg0));
      } catch (ClassCastException var2) {
         throw new sprznl((new StringBuilder()).insert(0, DataColumn.spr_u2156__u201C_("\u001c\u0013\u001d\u0014\u001e\u0000\u001c\u0017\u0015R\u0015\u0013\u0005\u0013KR")).append(var2.getMessage()).toString(), var2);
      } catch (IllegalArgumentException var3) {
         throw new sprznl((new StringBuilder()).insert(0, sprmqba.spr_u2156__u201C_("[TZSYG[PR\u0015RTBT\f\u0015")).append(var3.getMessage()).toString(), var3);
      }
   }

   private void spr_u2505__u2476_(com.spire.presentation.packages.sprndm arg0) {
      this.spr_u201D_ = arg0;
      com.spire.presentation.packages.sprdzl recoveredValue1 = ((com.spire.presentation.packages.sprndm)(arg0)).spr_u232D__u21AE_();
      com.spire.presentation.packages.sprhgm recoveredValue2 = ((com.spire.presentation.packages.sprdzl)(recoveredValue1)).spr_u25A1__u201D_();
      this.spr_u2031_ = recoveredValue2;
      return;
   }
}
