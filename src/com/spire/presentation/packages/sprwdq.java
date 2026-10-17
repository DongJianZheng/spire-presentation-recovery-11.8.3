package com.spire.presentation.packages;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public final class sprwdq {
   private boolean spr_u2020_;
   private final boolean[] spr_u203C_;
   private boolean spr_u201D_;
   private final sprjzp spr_u2031_;
   public final sprfaq spr_u2026_;


   public sprwdq(sprfaq cache, sprjzp entry, sprccq marker) {
      this(cache, entry);
   }

   private sprwdq(sprfaq cache, sprjzp entry) {
      this.spr_u2026_ = cache;
      this.spr_u2031_ = entry;
      this.spr_u203C_ = sprjzp.spr_u215F__u2535_(entry) ? null : new boolean[sprfaq.spr_u2444__u2534_(cache)];
   }

   public static boolean[] spr_u233B__u2535_(sprwdq editor) {
      return editor.spr_u203C_;
   }

   public static sprjzp spr_u258E__u2535_(sprwdq editor) {
      return editor.spr_u2031_;
   }

   public void spr_u2109__u00AE_/* $VF was: spr℉® */() throws IOException {
      synchronized (this.spr_u2026_) {
         sprfaq.spr_u2540__u2535_/* $VF was: spr╀┵ */(this.spr_u2026_, this, false);
      }
   }

   public sprrca spr_u258B__u2535_/* $VF was: spr▋┵ */(int i) throws IOException {
      synchronized (this.spr_u2026_) {
         if (sprjzp.spr_u2516__u2535_/* $VF was: spr┖┵ */(this.spr_u2031_) != this) {
            throw new IllegalStateException();
         }

         if (!sprjzp.spr_u215F__u2535_/* $VF was: spr⅟┵ */(this.spr_u2031_)) {
            return null;
         }

         sprrca sprrca;
         try {
            sprrca = sprfaq.spr_u25D0__u2535_/* $VF was: spr◐┵ */(this.spr_u2026_).spr_u2586__u00AE_/* $VF was: spr▆® */(sprjzp.spr_u322B__u20E1__u2535_/* $VF was: spr㈫⃡┵ */(this.spr_u2031_)[i]);
         } catch (FileNotFoundException filenotfoundexception) {
            return null;
         }

         return sprrca;
      }
   }

   public sprwda spr_u2153__u2535_/* $VF was: spr⅓┵ */(int i) throws IOException {
      synchronized (this.spr_u2026_) {
         if (sprjzp.spr_u2516__u2535_/* $VF was: spr┖┵ */(this.spr_u2031_) != this) {
            throw new IllegalStateException();
         }

         if (!sprjzp.spr_u215F__u2535_/* $VF was: spr⅟┵ */(this.spr_u2031_)) {
            this.spr_u203C_[i] = true;
         }

         File file1 = sprjzp.spr_u215D__u2535_/* $VF was: spr⅝┵ */(this.spr_u2031_)[i];

         sprwda sprwda;
         try {
            sprwda = sprfaq.spr_u25D0__u2535_/* $VF was: spr◐┵ */(this.spr_u2026_).spr_u2444__u00AE_/* $VF was: spr⑄® */(file1);
         } catch (FileNotFoundException filenotfoundexception) {
            return sprfaq.spr_u250F__u2534_/* $VF was: spr┏┴ */();
         }

         return new sprpyp(this, sprwda);
      }
   }

   public void spr_u232B__u2535_/* $VF was: spr⌫┵ */() throws IOException {
      synchronized (this.spr_u2026_) {
         sprwdq sprwdq;
         if (this.spr_u2020_) {
            sprwdq = this;
            sprfaq.spr_u2540__u2535_/* $VF was: spr╀┵ */(this.spr_u2026_, this, false);
            sprfaq.spr_u2023__u2535_/* $VF was: spr‣┵ */(this.spr_u2026_, this.spr_u2031_);
         } else {
            sprwdq = this;
            sprfaq.spr_u2540__u2535_/* $VF was: spr╀┵ */(this.spr_u2026_, this, true);
         }

         sprwdq.spr_u201D_ = true;
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u203B__u2535_() {
      com.spire.presentation.packages.sprfaq recoveredValue0 = ((com.spire.presentation.packages.sprwdq)(this)).spr_u2026_;
      com.spire.presentation.packages.sprfaq recoveredValue1 = recoveredValue0;
      monitorExitrecoveredValue2: {
synchronized ((java.lang.Object)(recoveredValue0)) {
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprwdq)(this)).spr_u201D_;
      joinrecoveredValue4: {
if ((recoveredValue3 ? 1 : 0) != 0) {
         
         break joinrecoveredValue4;
      } else {
         tryExitrecoveredValue6: {
   try {
            com.spire.presentation.packages.sprfaq recoveredValue7 = ((com.spire.presentation.packages.sprwdq)(this)).spr_u2026_;
            com.spire.presentation.packages.sprfaq.spr_u2540__u2535_((com.spire.presentation.packages.sprfaq)(recoveredValue7), (com.spire.presentation.packages.sprwdq)(this), (boolean)(((0 & 1) != 0)));
            
            break tryExitrecoveredValue6;
         } catch (java.io.IOException recoveredValue9) {
            
            break tryExitrecoveredValue6;
         }
         }
         
         break joinrecoveredValue4;
      }
      }
      
      break monitorExitrecoveredValue2;

      }
      }
      return;
   }


    public static  boolean spr_u252C__u2535_(sprwdq arg0, boolean arg1) {
        arg0.spr_u2020_ = arg1;
        return arg0.spr_u2020_;
    }
}
