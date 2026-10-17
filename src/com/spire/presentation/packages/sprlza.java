package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;

public class sprlza {
   private static sprade[] spr_u201D_;
   private sprwjb spr_u2031_;

   public spruhe spr_u2019__u203B_/* $VF was: spr’※ */() {
      return spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2153__u2031_/* $VF was: spr⅓‱ */().spr_u2019__u203B_/* $VF was: spr’※ */());
   }

   public sprije spr_u2518__u203B_/* $VF was: spr┘※ */() {
      return this.spr_u2031_.spr_u2518__u203B_/* $VF was: spr┘※ */();
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
   }

   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u2031_.spr_u2046_/* $VF was: spr⁆ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public sprlza(byte[] abyte) throws IOException {
      this(spr_u233E__u203B_/* $VF was: spr⌾※ */(abyte));
   }

   public sprade[] spr_u2042_/* $VF was: spr⁂ */() {
      sprere sprere;
      if ((sprere = this.spr_u2031_.spr_u2153__u2031_/* $VF was: spr⅓‱ */().spr_u2042_/* $VF was: spr⁂ */()) == null) {
         return spr_u201D_;
      }

      sprade[] asprade1 = new sprade[sprere.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprade[] asprade = asprade1;

      int i;
      for (int j = i = 0; j != sprere.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         sprade sprade = com.spire.presentation.packages.sprade.spr_u2531__u201C_/* $VF was: spr┱“ */(sprere.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprade[k] = sprade;
      }

      return asprade;
   }

   static {
      sprade[] asprade = new sprade[0];
      boolean flag = true;
      spr_u201D_ = asprade;
   }

   public sprwjb spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }

   public sprade[] spr_u25A2__u2042_/* $VF was: spr▢⁂ */(sprtzd sprtzd) {
      sprere sprere;
      if ((sprere = this.spr_u2031_.spr_u2153__u2031_/* $VF was: spr⅓‱ */().spr_u2042_/* $VF was: spr⁂ */()) == null) {
         return spr_u201D_;
      }

      ArrayList arraylist = new ArrayList();

      int i;
      for (int j = i = 0; j != sprere.spr_u2339_/* $VF was: spr⌹ */(); j = ++i) {
         sprade sprade;
         if ((sprade = com.spire.presentation.packages.sprade.spr_u2531__u201C_/* $VF was: spr┱“ */(sprere.spr_u2026__u222B_/* $VF was: spr…∫ */(i))).spr_u2509__u21C6_/* $VF was: spr┉⇆ */().equals(sprtzd)) {
            arraylist.add(sprade);
         }
      }

      if (arraylist.size() == 0) {
         return spr_u201D_;
      }

      sprade[] asprade = new sprade[arraylist.size()];
      boolean flag = true;
      return (com.spire.presentation.packages.sprade[])arraylist.toArray(asprade);
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprlza)) {
         return false;
      }

      sprlza sprlza = (sprlza)object;
      return this.spr_u2509__u201D_/* $VF was: spr┉” */().equals(sprlza.spr_u2509__u201D_/* $VF was: spr┉” */());
   }

   public boolean spr_u2557__u2042_/* $VF was: spr╗⁂ */(sprja sprja) throws sprfxa {
      spryge spryge = this.spr_u2031_.spr_u2153__u2031_/* $VF was: spr⅓‱ */();

      sprga sprga;
      try {
         OutputStream outputstream = (sprga = sprja.spr_u2446_/* $VF was: spr⑆ */(this.spr_u2031_.spr_u2518__u203B_/* $VF was: spr┘※ */())).spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(spryge.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
      } catch (Exception exception) {
         throw new sprfxa(
            new StringBuilder()
               .insert(0, sprmxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f|\u0018p\u0015wYf\u00162\t`\u0016q\u001ca\n2\n{\u001e|\u0018f\f`\u001c(Y"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return sprga.spr_u2519_/* $VF was: spr┙ */(this.spr_u2031_.spr_u2046_/* $VF was: spr⁆ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */());
   }

   public sprdce spr_u2503__u203B_/* $VF was: spr┃※ */() {
      return this.spr_u2031_.spr_u2153__u2031_/* $VF was: spr⅓‱ */().spr_u2503__u203B_/* $VF was: spr┃※ */();
   }

   @Override
   public int hashCode() {
      return this.spr_u2509__u201D_/* $VF was: spr┉” */().hashCode();
   }

   public sprlza(sprwjb sprwjb) {
      this.spr_u2031_ = sprwjb;
   }

   private static sprwjb spr_u233E__u203B_(byte[] arg0) throws IOException {
      try {
         return sprwjb.spr_u2531__u201C_(sprvva.spr_u25D1__u2019_(arg0));
      } catch (ClassCastException var2) {
         throw new sprpcb((new StringBuilder()).insert(0, spryny.spr_u2156__u201C_("WHVOU[WL^\t^HNH\u0000\t")).append(var2.getMessage()).toString(), var2);
      } catch (IllegalArgumentException var3) {
         throw new sprpcb((new StringBuilder()).insert(0, sprmxn.spr_u2156__u201C_("\u007f\u0018~\u001f}\u000b\u007f\u001cvYv\u0018f\u0018(Y")).append(var3.getMessage()).toString(), var3);
      }
   }
}
