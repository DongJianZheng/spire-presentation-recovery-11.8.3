package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public abstract class sprsin extends sprfsn {
   private sprpdja spr_u203C_;
   public sprwin spr_u201D_;
   private sprjeka spr_u2031_ = new sprjeka();

   @sprtea
   public abstract void spr_u253C__u2508_/* $VF was: spr┼┈ */(sprxln sprxln);

   @sprtea
   public abstract void spr_u258D__u2507_/* $VF was: spr▍┇ */(sprmrn sprmrn);

   @sprtea
   public abstract void spr_u2583__u2507_/* $VF was: spr▃┇ */(sprson sprson);

   public void spr_u25A4__u2507_/* $VF was: spr▤┇ */(String s, sprhhp sprhhp, boolean i) {
      sprkln sprkln = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u3180__u2508_/* $VF was: sprㆀ┈ */(sprhhp.spr_u251E__u2510_/* $VF was: spr┞┐ */());
      Iterator iterator;
      Iterator iterator1 = iterator = new sprcop(s).iterator();

      while (iterator1.hasNext()) {
         int j = (Integer)iterator.next();
         iterator1 = iterator;
         sprkln.spr_u2504__u2508_/* $VF was: spr┄┈ */(j, (boolean)i);
      }
   }

   @sprtea
   public abstract void spr_u2102__u2507_/* $VF was: sprℂ┇ */(sprsqn sprsqn);

   @sprtea
   public abstract void spr_u2528__u2507_/* $VF was: spr┨┇ */(sprwln sprwln);

   @sprtea
   public abstract void spr_u2021__u00AC_/* $VF was: spr‡¬ */();

   public void spr_u250B__u2508_/* $VF was: spr┋┈ */(sprenn sprenn) {
      sprehn sprehn;
      if ((sprehn = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprenn, sprehn.class)) != null && this.spr_u2031_.size() > 0 && this.spr_u2031_.spr_u2579__u2506_/* $VF was: spr╹┆ */() == sprehn
         )
       {
         this.spr_u201D_.spr_u2109__u00AC_/* $VF was: spr℉¬ */();
         this.spr_u2031_.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
      }
   }

   @sprtea
   public abstract void spr_u2502__u2508_/* $VF was: spr│┈ */(sprpin sprpin);

   public sprsin(sprcjn sprcjn) {
      super(sprcjn);
      this.spr_u203C_ = new sprpdja();
      this.spr_u201D_ = new sprwin(this.spr_u203C_, sprcjn.spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u215C__u2507_/* $VF was: spr⅜┇ */());
   }

   @sprtea
   public abstract void spr_u2550__u2507_/* $VF was: spr═┇ */(sprzmn sprzmn);

   @sprtea
   public abstract void spr_u2533__u2507_/* $VF was: spr┳┇ */(sprthn sprthn);

   @sprtea
   public abstract void spr_u25A0__u2507_/* $VF was: spr■┇ */(sprmrn sprmrn);

   @sprtea
   public abstract void spr_u2519__u2507_/* $VF was: spr┙┇ */();

   public void spr_u2595__u2507_/* $VF was: spr▕┇ */(sprenn sprenn, boolean i) {
      sprehn sprehn;
      if ((sprehn = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprenn, sprehn.class)) != null) {
         this.spr_u201D_.spr_u2541__u00A9_/* $VF was: spr╁© */("a");
         String s2;
         if (sprehn.spr_u2527__u2019_/* $VF was: spr┧’ */()) {
            s2 = sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0003P\u0005");
            Object[] aobject = new Object[1];
            boolean flag1 = true;
            aobject[0] = sprehn.spr_u2504__u21C7_/* $VF was: spr┄⇇ */();
            s2 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject);
         } else {
            s2 = sprehn.spr_u2504__u21C7_/* $VF was: spr┄⇇ */();
         }

         String s = s2;
         String s3;
         String s4;
         if (i) {
            s3 = "xlink:href";
            s4 = s;
         } else {
            s3 = "href";
            s4 = s;
         }

         this.spr_u201D_.spr_u253B__u00A9_/* $VF was: spr┻© */(s3, s4);
         String s1 = sprehn.spr_u201D__u2509_/* $VF was: spr”┉ */() != null ? sprraia.spr_u222E__u222B__uFEFF__u2014_/* $VF was: spr∮∫﻿— */(sprehn.spr_u201D__u2509_/* $VF was: spr”┉ */()) : "";
         boolean flag = !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s1, "")
            && !sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\\\"C!").equals(s1)
            && !sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0010\u0019\u0012\u001d\u000e\f").equals(s1)
            && !sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("p3@7").equals(s1);
         if (flag) {
            this.spr_u201D_.spr_u253B__u00A9_/* $VF was: spr┻© */("target", sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u001a\f\u0019\u000e\u0013"));
         }

         this.spr_u2031_.spr_u252A__u2522_/* $VF was: spr┪┢ */(sprehn);
      }
   }

   @sprtea
   public void spr_u233A__u2508_/* $VF was: spr⌺┈ */() {
      this.spr_u203C_.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      this.spr_u258E__u2507_/* $VF was: spr▎┇ */().spr_u251C__u2507_/* $VF was: spr├┇ */(this.spr_u203C_, true);
      this.spr_u203C_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }
}
