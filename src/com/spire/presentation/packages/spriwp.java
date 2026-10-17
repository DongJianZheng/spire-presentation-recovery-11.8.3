package com.spire.presentation.packages;


import com.spire.presentation.packages.spratp;
import com.spire.presentation.packages.sprdlca;
import com.spire.presentation.packages.sprdwp;
import com.spire.presentation.packages.sprhrp;
import com.spire.presentation.packages.sprkcp;
import com.spire.presentation.packages.sprrca;
import com.spire.presentation.packages.sprsia;
import com.spire.presentation.packages.sprvwp;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

public final class spriwp implements sprrca {
   private boolean spr_u2026_;
   private final sprsia spr_u203C_;
   private final Inflater spr_u201D_;
   private int spr_u2031_;

   @Override
   public long spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp sprhrp, long i) throws IOException {
      if (i < 0L) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("|DjX]RkSj\u001d\"\u001d.\u0007>")).append(i).toString()
         );
      }

      if (this.spr_u2026_) {
         throw new IllegalStateException(sprkcp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u000b\u0005\u0014\u000f\u0003"));
      }

      if (i == 0L) {
         return 0L;
      }

      while (true) {
         boolean flag = this.spr_u2327__u2536_/* $VF was: spr⌧┶ */();

         try {
            sprdwp sprdwp = sprhrp.spr_u222C__u2536_/* $VF was: spr∬┶ */(1);
            int j;
            if ((j = this.spr_u201D_.inflate(sprdwp.spr_u2026_, sprdwp.spr_u201C_, 2048 - sprdwp.spr_u201C_)) > 0) {
               sprdwp.spr_u201C_ += j;
               sprhrp.spr_u2031_ += j;
               return j;
            }

            if (this.spr_u201D_.finished() || this.spr_u201D_.needsDictionary()) {
               this.spr_u2512__u2536_/* $VF was: spr┒┶ */();
               if (sprdwp.spr_u2020_ == sprdwp.spr_u201C_) {
                  sprhrp.spr_u201D_ = sprdwp.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
                  sprgvp.spr_u258A__u252B_/* $VF was: spr▊┫ */(sprdwp);
               }

               return -1L;
            }

            if (flag) {
               throw new EOFException(sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("NqHl^{\u001d{Ev\\kNjXz\u001dnO{P\u007fIkO{Qg"));
            }
         } catch (DataFormatException dataformatexception) {
            throw new IOException(dataformatexception);
         }
      }
   }

   public spriwp(sprrca sprrca, Inflater inflater) {
      this(sprvwp.spr_u2021__u2535_/* $VF was: spr‡┵ */(sprrca), inflater);
   }

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return this.spr_u203C_.spr_u2527__u00A9_/* $VF was: spr┧© */();
   }

   public boolean spr_u2327__u2536_/* $VF was: spr⌧┶ */() throws IOException {
      if (!this.spr_u201D_.needsInput()) {
         return false;
      }

      this.spr_u2512__u2536_/* $VF was: spr┒┶ */();
      if (this.spr_u201D_.getRemaining() != 0) {
         throw new IllegalStateException(sprkcp.spr_u2156__u201C_/* $VF was: spr⅖“ */("X"));
      }

      if (this.spr_u203C_.spr_u2550__u00A9_/* $VF was: spr═© */()) {
         return true;
      }

      sprdwp sprdwpx;
      sprdwp sprdwpx__local85_14 = sprdwpx = this.spr_u203C_.spr_u2476__u00AC_/* $VF was: spr⑶¬ */().spr_u201D_;
      this.spr_u2031_ = sprdwpx__local85_14.spr_u201C_ - sprdwpx__local85_14.spr_u2020_;
      this.spr_u201D_.setInput(sprdwpx__local85_14.spr_u2026_, sprdwpx__local85_14.spr_u2020_, this.spr_u2031_);
      return false;
   }

   public spriwp(sprsia sprsia, Inflater inflater) {
      if (sprsia == null) {
         throw new IllegalArgumentException(sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("NqHl^{\u001d#\u0000>SkQr"));
      }

      if (inflater == null) {
         throw new IllegalArgumentException(sprkcp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\t\f\u000b\u000b\u0013\u000f\u0015JZWG\u0004\u0012\u0006\u000b"));
      }

      this.spr_u203C_ = sprsia;
      this.spr_u201D_ = inflater;
   }

   @Override
   public void close() throws IOException {
      if (!this.spr_u2026_) {
         this.spr_u201D_.end();
         this.spr_u2026_ = true;
         this.spr_u203C_.close();
      }
   }

   private /* synthetic */ void spr_u2512__u2536_() throws IOException {
        if (this.spr_u2031_ == 0) {
            return;
        }
        spriwp spriwp2 = this;
        spriwp spriwp3 = this;
        int n = spriwp2.spr_u2031_ - spriwp3.spr_u201D_.getRemaining();
        spriwp3.spr_u2031_ -= n;
        spriwp2.spr_u203C_.spr_u21A1__uFEFF__u2014_((long)n);
    }
}
