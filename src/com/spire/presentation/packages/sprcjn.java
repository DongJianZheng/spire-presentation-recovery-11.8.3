package com.spire.presentation.packages;


import com.spire.presentation.packages.spravp;
import com.spire.presentation.packages.sprazia;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprfzo;
import com.spire.presentation.packages.sprgfja;
import com.spire.presentation.packages.sprjin;
import com.spire.presentation.packages.sprkln;
import com.spire.presentation.packages.sprnzm;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprqt;
import com.spire.presentation.packages.sprron;
import com.spire.presentation.packages.sprrup;
import com.spire.presentation.packages.sprsyia;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtqo;
import com.spire.presentation.packages.spruo;
import com.spire.presentation.packages.sprvqo;
import com.spire.presentation.packages.sprwin;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprznp;
import com.spire.presentation.packages.sprzvm;
import java.util.ArrayList;
import java.util.Iterator;

@sprtea
public abstract class sprcjn {
   private spruo spr_u2019_;
   public sprqt spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private sprron spr_u2020_;
   private sprjin spr_u2026_;
   private spravp spr_u203C_ = new spravp();
   private sprcjn spr_u201D_;
   private sprwin spr_u2031_;

   public abstract sprjin spr_u2546__u2509_/* $VF was: spr╆┉ */();

   @sprtea
   public abstract void spr_u2031__u250A_/* $VF was: spr‱┊ */();

   @sprtea
   public void spr_u2556__u2508_/* $VF was: spr╖┈ */(int i, String s) {
      this.spr_u00B6_.spr_u251A__u2013_/* $VF was: spr┚– */(i, this.spr_u2018_, s);
   }

   @sprtea
   public spruo spr_u2520__u00AC_/* $VF was: spr┠¬ */() {
      return this.spr_u2019_;
   }

   public sprvqo[] spr_u2592__u2507_/* $VF was: spr▒┇ */() {
      sprwvn sprwvn = new sprwvn(this.spr_u203C_.size());
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u203C_.spr_u2517__u251F_/* $VF was: spr┗┟ */().iterator();

      while (iterator1.hasNext()) {
         sprkln sprkln = (sprkln)iterator.next();
         iterator1 = iterator;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprkln.spr_u06E9__u2508_/* $VF was: spr۩┈ */());
      }

      return (sprvqo[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(sprwvn), sprvqo.class);
   }

   @sprtea
   public void spr_u25A1__u2509_/* $VF was: spr□┉ */(sprcjn sprcjn) {
      this.spr_u201D_ = sprcjn;
   }

   @sprtea
   public int spr_u2026__u250A_/* $VF was: spr…┊ */() {
      return this.spr_u201C_;
   }

   public sprcjn(sprwin sprwin, sprron sprron, int i) {
      this.spr_u2031_ = sprwin;
      this.spr_u2020_ = sprron;
      this.spr_u2018_ = i;
      this.spr_u00B6_ = sprron.spr_u2159__u00AC_/* $VF was: spr⅙¬ */();
      this.spr_u2019_ = sprron.spr_u2520__u00AC_/* $VF was: spr┠¬ */();
   }

   @sprtea
   public void spr_u2154__u2509_/* $VF was: spr⅔┉ */(int i) {
      this.spr_u201C_ = i;
   }

   public sprron spr_u253E__u2508_/* $VF was: spr┾┈ */() {
      return this.spr_u2020_;
   }

   @sprtea
   public sprqt spr_u2159__u00AC_/* $VF was: spr⅙¬ */() {
      return this.spr_u00B6_;
   }

   @sprtea
   public sprwin spr_u258E__u2507_/* $VF was: spr▎┇ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public sprkln spr_u3180__u2508_/* $VF was: sprㆀ┈ */(sprfzo sprfzo) {
      if (this.spr_u201D_ != null) {
         return this.spr_u201D_.spr_u3180__u2508_/* $VF was: sprㆀ┈ */(sprfzo);
      }

      String s = this.spr_u253B__u2509_/* $VF was: spr┻┉ */(sprfzo);
      sprkln sprkln;
      if ((sprkln = (sprkln)this.spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s)) == null) {
         sprkln = new sprkln(sprfzo);
         this.spr_u203C_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s, sprkln);
      }

      return sprkln;
   }

   public abstract String spr_u25A5__u2509_/* $VF was: spr▥┉ */(byte[] abyte, sprtqo sprtqo);

   @sprtea
   public String spr_u252C__u2509_/* $VF was: spr┬┉ */(byte[] abyte, sprtqo sprtqo) {
      return this.spr_u25A5__u2509_/* $VF was: spr▥┉ */(this.spr_u3028__u2507_/* $VF was: spr〨┇ */().spr_u2586__u2508_/* $VF was: spr▆┈ */(abyte), sprtqo);
   }

   @sprtea
   public sprjin spr_u3028__u2507_/* $VF was: spr〨┇ */() {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = this.spr_u2546__u2509_/* $VF was: spr╆┉ */();
      }

      return this.spr_u2026_;
   }

   @sprtea
   public abstract String spr_u253B__u2509_/* $VF was: spr┻┉ */(sprfzo sprfzo);

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @sprtea
   public String spr_u322C__u20DD__u2509_/* $VF was: spr㈬⃝┉ */(String s, byte[] abyte, boolean i) {
      String s1 = this.spr_u21A1__u2509_/* $VF was: spr↡┉ */(s, (boolean)i);
      sprnzm sprnzmx = new sprnzm(s, s1);
      this.spr_u2520__u00AC_/* $VF was: spr┠¬ */().spr_u2508__u2013_/* $VF was: spr┈– */(sprnzmx);
      spreen spreen;
      sprnzm sprnzmx__local127_14 = sprnzmx;
      if (sprnzmx__local127_14.spr_u2553__u2506_/* $VF was: spr╓┆ */()) {
         spreen = sprnzmx__local127_14.spr_u203B__u2507_/* $VF was: spr※┇ */();
      } else {
         this.spr_u2019__u2509_/* $VF was: spr’┉ */();
         if (!sprsyia.spr_u2547__u2516_/* $VF was: spr╇┖ */(this.spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u2522__u00A9_/* $VF was: spr┢© */())) {
            sprsyia.spr_u3181__u2326__uFEFF__u2014_/* $VF was: sprㆁ⌦﻿— */(this.spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u2522__u00A9_/* $VF was: spr┢© */());
         }

         String s2 = sprazia.spr_u2023__u2326__uFEFF__u2014_/* $VF was: spr‣⌦﻿— */(this.spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u2522__u00A9_/* $VF was: spr┢© */(), sprnzmx__local127_14.spr_u00A7__u2507_/* $VF was: spr§┇ */());
         spreen = new sprgfja(s2, 2);
      }

      if (sprnzmx__local127_14.spr_u250A__u2507_/* $VF was: spr┊┇ */()) {
         spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
      } else {
         boolean flag = false /* VF: Semaphore variable */;

         try {
            flag = true;
            spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
            flag = false;
         } finally {
            if (flag) {
               if (spreen != null) {
                  spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               }
            }
         }

         if (spreen != null) {
            spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         } else {
         }
      }

      return sprnzmx__local127_14.spr_u2506__u2506_/* $VF was: spr┆┆ */()
         ? sprnzmx__local127_14.spr_u322D__u20DF__u2506_/* $VF was: spr㈭⃟┆ */()
         : this.spr_u21A1__u2509_/* $VF was: spr↡┉ */(sprnzmx__local127_14.spr_u00A7__u2507_/* $VF was: spr§┇ */(), (boolean)i);
   }

   @sprtea
   public int spr_u2551__u2509_/* $VF was: spr║┉ */() {
      return ++this.spr_u201C_;
   }

   private /* synthetic */ String spr_u21A1__u2509_(String arg0, boolean arg1) {
        if (sprrup.spr_u2524__u252A_((String)arg0)) {
            String string = arg0;
            return string;
        }
        String string = arg1 ? sprazia.spr_u2579__u2326__uFEFF__u2014_((String)arg0) : sprrup.spr_u2526__u252A_((String)this.spr_u253E__u2508_().spr_u2543__u00AC_(), (String)arg0);
        return string;
    }

   private void spr_u2019__u2509_() {
      java.lang.String recoveredValue0 = "rfSlUqCf\u0000eIoE+S*\u0000`AmNlT#Bf\u0000tRjTwEm\u0000wO#DjSh\u000e#wkEm\u0000pAuImG#TkE#DlCvMfNw\u0000wO#A#SwRfAn\u0000fIwHfR#rfSlUqCfflLgEq\u0000pHlUoD#Bf\u0000pPfCjFjEg\u0000lR#e{PlRwenBfDgEginAdEp\f#e{PlRwenBfDgEgflNwS/\u0000FXsOqTFMaEgDfD@Sp\f#AmD#e{PlRwenBfDgEgsuG#SkOvLg\u0000aE#SfT#Oq\u0000`UpTlM#SwRfAnS#SkOvLg\u0000aE#PqOuIgEg\u0000uIb\u0000QEpOvR`EPAuImG@AoLaA`K-";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprzvm.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      java.lang.String recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprron recoveredValue3 = ((com.spire.presentation.packages.sprcjn)(this)).spr_u253E__u2508_();
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprron)(recoveredValue3)).spr_u2522__u00A9_();
      boolean recoveredValue5 = com.spire.presentation.packages.sprznp.spr_u2589__u252A_((java.lang.String)(recoveredValue4));
      if (!((recoveredValue5 ? 1 : 0) != 0)) {
         java.lang.IllegalStateException recoveredValue7 = new java.lang.IllegalStateException((java.lang.String)(recoveredValue2));
         throw recoveredValue7;
      }
      return;
   }
}
