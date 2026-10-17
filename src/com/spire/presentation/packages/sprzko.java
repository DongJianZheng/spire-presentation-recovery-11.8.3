package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprzko extends sprrzn {
   @sprtea
   public static final String spr_u201D_ = "OFD";
   @sprtea
   public static final String spr_u2031_ = "1.0";

   @sprtea
   @Override
   public String spr_u2476__u250E_/* $VF was: spr⑶┎ */() {
      return spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("%=.a\u0005\u001d\u000e");
   }

   @sprtea
   public sprdz spr_u322B__u20E1__u2513_/* $VF was: spr㈫⃡┓ */() {
      sprdz sprdz = this.spr_u21A1__u250E_/* $VF was: spr↡┎ */(sprexo.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\nE'I\u0001_"));
      sprvrx sprvrx = new sprvrx(sprdz.size());
      Object object = null;
      Iterator iterator;
      Iterator iterator1 = iterator = sprdz.iterator();

      while (iterator1.hasNext()) {
         sprnco sprnco = (sprnco)iterator.next();
         object = new sprpfo(sprnco);
         iterator1 = iterator;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      }

      return sprvrx;
   }

   @sprtea
   public sprzko(sprnco sprnco) {
      super(sprnco);
   }

   @sprtea
   public sprzko(sprpfo sprpfo) {
      this();
      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprpfo);
   }

   @sprtea
   public sprpfo spr_u2031__u2513_/* $VF was: spr‱┓ */() {
      sprnco sprnco;
      return (sprnco = this.spr_u2022__u250E_/* $VF was: spr•┎ */(spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e4)\u0019%?3"))) == null ? null : new sprpfo(sprnco);
   }

   @sprtea
   public sprpfo spr_u2523__u2513_/* $VF was: spr┣┓ */(int i) {
      return (sprpfo)this.spr_u322B__u20E1__u2513_/* $VF was: spr㈫⃡┓ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   @sprtea
   public sprzko spr_u2502__u2513_/* $VF was: spr│┓ */(sprpfo sprpfo) {
      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprpfo);
      return this;
   }

   @sprtea
   public String spr_u201D_/* $VF was: spr” */() {
      return "1.0";
   }

   @sprtea
   public sprzko() {
      super("OFD");
      this.spr_u258E__u2511_/* $VF was: spr▎┑ */("Version", "1.0");
      this.spr_u258E__u2511_/* $VF was: spr▎┑ */(sprexo.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\nE1_\u0015C"), "OFD");
   }

   @sprtea
   public String spr_u2158__u250F_/* $VF was: spr⅘┏ */() {
      return "OFD";
   }

   @sprtea
   public sprzko(sprdz sprdz) {
      this();
      Iterator iterator = sprdz.iterator();

      while (iterator.hasNext()) {
         sprpfo sprpfo;
         if ((sprpfo = (sprpfo)iterator.next()) != null) {
            this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprpfo);
         }
      }
   }
}
