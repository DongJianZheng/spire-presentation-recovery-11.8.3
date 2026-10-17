package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class sprdeq implements Iterator<String> {
   public String spr_u203C_;
   public boolean spr_u201D_;
   public final Iterator<sprfcq> spr_u2031_;
   public final com.spire.presentation.packages.sprydq spr_u2026_;

   @Override
   public void remove() {
      if (!this.spr_u201D_) {
         throw new IllegalStateException(
            sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u0003\u0016\t\r\u0003SO[\u0004\u001e\u0000\u0014\u0014\u001eF\u0015\u0003\u0003\u0012SO")
         );
      }

      this.spr_u2031_.remove();
   }

   public sprdeq(sprydq sprydq) throws IOException {
      this.spr_u2026_ = sprydq;
      this.spr_u2031_ = sprydq.spr_u2444__u2532_/* $VF was: spr⑄┲ */(this.spr_u2026_).spr_u00B6__u2534_/* $VF was: spr¶┴ */();
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean hasNext() {
      if (this.spr_u203C_ != null) {
         return true;
      }

      this.spr_u201D_ = false;

      while (this.spr_u2031_.hasNext()) {
         sprfcq sprfcq = this.spr_u2031_.next();

         boolean flag;
         label49: {
            try {
               try {
                  sprsia sprsia = sprvwp.spr_u2021__u2535_/* $VF was: spr‡┵ */(sprfcq.spr_u233B__u2534_/* $VF was: spr⌻┴ */(0));
                  this.spr_u203C_ = sprsia.spr_u252B__u00A9_/* $VF was: spr┫© */();
                  flag = true;
                  break label49;
               } catch (IOException ioexception) {
               }
            } catch (Throwable throwable) {
               sprfcq.close();
               throw throwable;
            }

            sprfcq.close();
            continue;
         }

         sprfcq.close();
         return flag;
      }

      return false;
   }

   public String spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      }

      String s = this.spr_u203C_;
      this.spr_u203C_ = null;
      this.spr_u201D_ = true;
      return s;
   }

   @Override
   public String next() {
      return this.spr_u253A__u2536_();
   }
}
