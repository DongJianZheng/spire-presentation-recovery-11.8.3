package com.spire.presentation.packages;

import com.spire.psmodel.ai.common.okio.Deflater;
import java.io.IOException;

public final class sprivp implements sprwda {
   private final Deflater spr_u203C_;
   private final sprhla spr_u201D_;
   private boolean spr_u2031_;

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void close() throws IOException {
      if (!this.spr_u2031_) {
         Throwable throwable = null;

         sprivp sprivp;
         label63: {
            label62: {
               label61: {
                  Throwable throwable6;
                  label60: {
                     label59: {
                        label58: {
                           label57: {
                              label56: {
                                 label55: {
                                    try {
                                       this.spr_u2593__u2536_/* $VF was: spr▓┶ */();
                                    } catch (Throwable throwable5) {
                                       throwable = throwable5;

                                       try {
                                          sprivp = this;
                                          break label55;
                                       } catch (Throwable throwable4) {
                                          throwable6 = throwable4;
                                          if (throwable5 != null) {
                                             break label57;
                                          }
                                          break label56;
                                       }
                                    }

                                    sprivp = this;
                                 }

                                 try {
                                    sprivp.spr_u203C_.spr_u2502__u00AE_/* $VF was: spr│® */();
                                    break label58;
                                 } catch (Throwable throwable3) {
                                    throwable6 = throwable3;
                                    if (throwable != null) {
                                       break label57;
                                    }
                                 }
                              }

                              throwable = throwable6;
                           }

                           try {
                              sprivp = this;
                              break label59;
                           } catch (Throwable throwable2) {
                              throwable6 = throwable2;
                              if (throwable != null) {
                                 break label61;
                              }
                              break label60;
                           }
                        }

                        sprivp = this;
                     }

                     try {
                        sprivp.spr_u201D_.close();
                        break label62;
                     } catch (Throwable throwable1) {
                        throwable6 = throwable1;
                        if (throwable != null) {
                           break label61;
                        }
                     }
                  }

                  throwable = throwable6;
               }

               sprivp = this;
               break label63;
            }

            sprivp = this;
         }

         sprivp.spr_u2031_ = true;
         if (throwable != null) {
            sprdtp.spr_u2505__u252B_/* $VF was: spr┅┫ */(throwable);
         }
      }
   }

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return this.spr_u201D_.spr_u2527__u00A9_/* $VF was: spr┧© */();
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprksf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u001e\"\u0017%\u000f!\t\u0017\u0012*\u0010l"))
         .append(this.spr_u201D_)
         .append(")")
         .toString();
   }

   public void spr_u2593__u2536_/* $VF was: spr▓┶ */() throws IOException {
      this.spr_u203C_.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      this.spr_u2157__u2536_/* $VF was: spr⅗┶ */(false);
   }

   @Override
   public void spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp sprhrp, long i) throws IOException {
      long k = i;
      sprdtp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(sprhrp.spr_u2031_, 0L, i);

      while (k > 0L) {
         sprdwp sprdwp = sprhrp.spr_u201D_;
         int j = (int)Math.min(i, sprdwp.spr_u201C_ - sprdwp.spr_u2020_);
         this.spr_u203C_.spr_u232C__u2536_/* $VF was: spr⌬┶ */(sprdwp.spr_u2026_, sprdwp.spr_u2020_, j);
         this.spr_u2157__u2536_/* $VF was: spr⅗┶ */(false);
         sprhrp.spr_u2031_ -= j;
         sprdwp.spr_u2020_ += j;
         if (sprdwp.spr_u2020_ == sprdwp.spr_u201C_) {
            sprhrp.spr_u201D_ = sprdwp.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
            sprgvp.spr_u258A__u252B_/* $VF was: spr▊┫ */(sprdwp);
         }

         k = i -= j;
      }
   }

   public sprivp(sprhla sprhla, Deflater deflater) {
      if (sprhla == null) {
         throw new IllegalArgumentException(sprory.spr_u2156__u201C_/* $VF was: spr⅖“ */("SBU_CH\u0000\u0010\u001d\rNXLA"));
      }

      if (deflater == null) {
         throw new IllegalArgumentException(sprksf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012*\u001d(\u001a0\u001e6[yFd\u00151\u0017("));
      }

      this.spr_u201D_ = sprhla;
      this.spr_u203C_ = deflater;
   }

   @Override
   public void flush() throws IOException {
      this.spr_u2157__u2536_/* $VF was: spr⅗┶ */(true);
      this.spr_u201D_.flush();
   }

   public sprivp(sprwda sprwda, Deflater deflater) {
      this(sprvwp.spr_u2595__u252B_/* $VF was: spr▕┫ */(sprwda), deflater);
   }

   private void spr_u2157__u2536_(boolean arg0) throws IOException {
      sprhrp var2 = this.spr_u201D_.spr_u2476__u00AC_();

      while(true) {
         sprdwp var3 = var2.spr_u222C__u2536_(1);
         int var4;
         if ((arg0 ? (var4 = this.spr_u203C_.spr_u25A1__u252B_(var3.spr_u2026_, var3.spr_u201C_, 2048 - var3.spr_u201C_, 2)) : (var4 = this.spr_u203C_.spr_u253E__u2536_(var3.spr_u2026_, var3.spr_u201C_, 2048 - var3.spr_u201C_))) > 0) {
            var3.spr_u201C_ += var4;
            var2.spr_u2031_ += (long)var4;
            this.spr_u201D_.spr_u2500__u00AE_();
         } else if (this.spr_u203C_.spr_u233B__u2536_()) {
            if (var3.spr_u2020_ == var3.spr_u201C_) {
               var2.spr_u201D_ = var3.spr_u2153__u2506_();
               sprgvp.spr_u258A__u252B_(var3);
            }

            return;
         }
      }
   }
}
