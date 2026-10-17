package com.spire.presentation.packages;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class sprtzp implements Iterator<sprfcq> {
   public final sprfaq spr_u203C_;

   public sprfcq spr_u2026_;
   public final Iterator<sprjzp> spr_u201D_;
   public sprfcq spr_u2031_;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void remove() {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(sprdgha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010K\u000fA\u0014KJ\u0007BL\u0007H\r\\\u0007\u000e\fK\u001aZJ\u0007"));
      }

      label35: {
         try {
            try {
               this.spr_u203C_.spr_u252A__u00A9_/* $VF was: spr┪© */(sprfcq.spr_u251D__u2535_/* $VF was: spr┝┵ */(this.spr_u2031_));
               break label35;
            } catch (IOException ioexception) {
            }
         } catch (Throwable throwable) {
            this.spr_u2031_ = null;
            throw throwable;
         }

         this.spr_u2031_ = null;
         return;
      }

      this.spr_u2031_ = null;
   }

   @Override
   public boolean hasNext() {
      if (this.spr_u2026_ != null) {
         return true;
      }

      synchronized (this.spr_u203C_) {
         if (sprfaq.spr_u224B__u2535_/* $VF was: spr≋┵ */(this.spr_u203C_)) {
            return false;
         }

         for (sprtzp sprtzp = this; sprtzp.spr_u201D_.hasNext(); sprtzp = this) {
            sprfcq sprfcq;
            if ((sprfcq = this.spr_u201D_.next().spr_u2541__u2536_/* $VF was: spr╁┶ */()) != null) {
               this.spr_u2026_ = sprfcq;
               return true;
            }
         }

         return false;
      }
   }

   public sprfcq spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      }

      this.spr_u2031_ = this.spr_u2026_;
      this.spr_u2026_ = null;
      return this.spr_u2031_;
   }

   public sprtzp(sprfaq sprfaq) {
      this.spr_u203C_ = sprfaq;
      this.spr_u201D_ = new ArrayList<sprjzp>(sprfaq.spr_u2510__u2534_/* $VF was: spr┐┴ */(this.spr_u203C_).values()).iterator();
   }

   @Override
   public sprfcq next() {
      return this.spr_u253A__u2536_();
   }
}
