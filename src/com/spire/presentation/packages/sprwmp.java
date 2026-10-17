package com.spire.presentation.packages;

import java.io.IOException;
import java.net.ProtocolException;

public class sprwmp implements sprpfa {
   public final sprvqp spr_u201D_;

   private final sprecq spr_u2026_;
   private final int spr_u203C_;
   private int spr_u2031_;

   public sprwmp(sprvqp sprvqp, int i, sprecq sprecq) {
      this.spr_u201D_ = sprvqp;
      this.spr_u203C_ = i;
      this.spr_u2026_ = sprecq;
   }

   @Override
   public sprzba spr_u2447__u00AE_/* $VF was: spr⑇® */() {
      return this.spr_u201D_.spr_u2020_.spr_u2447__u00AE_/* $VF was: spr⑇® */();
   }

   @Override
   public sprecq spr_u2120__u00AE_/* $VF was: spr℠® */() {
      return this.spr_u2026_;
   }

   @Override
   public sprkaq spr_u252D__u00AE_/* $VF was: spr┭® */(sprecq sprecq) throws IOException {
      this.spr_u2031_++;
      if (this.spr_u203C_ > 0) {
         sprjga sprjgax = this.spr_u201D_.spr_u2021_.spr_u322D__u20DF__u2534_/* $VF was: spr㈭⃟┴ */().get(this.spr_u203C_ - 1);
         sprbfq sprbfq = this.spr_u2447__u00AE_/* $VF was: spr⑇® */().spr_u2595__u00AE_/* $VF was: spr▕® */().spr_u233E__u2534_/* $VF was: spr⌾┴ */();
         if (!sprecq.spr_u258C__u2533_/* $VF was: spr▌┳ */().spr_u00A7__u2533_/* $VF was: spr§┳ */().equals(sprbfq.spr_u252A__u2532_/* $VF was: spr┪┲ */())
            || sprecq.spr_u258C__u2533_/* $VF was: spr▌┳ */().spr_u2541__u2534_/* $VF was: spr╁┴ */() != sprbfq.spr_u2500__u2532_/* $VF was: spr─┲ */()) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012M\b_\u0013Z\u0017\b\u0015F\bM\u000eK\u0019X\bG\u000e\b"))
                  .append(sprjgax)
                  .append(
                     sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Vy\u0003g\u00024\u0004q\u0002u\u001fzV`\u001eqVg\u0017y\u00134\u001e{\u0005`Vu\u0018pVd\u0019f\u0002")
                  )
                  .toString()
            );
         }

         if (this.spr_u2031_ > 1) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012M\b_\u0013Z\u0017\b\u0015F\bM\u000eK\u0019X\bG\u000e\b"))
                  .append(sprjgax)
                  .append(sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Vy\u0003g\u00024\u0015u\u001axVd\u0004{\u0015q\u0013p^=Vq\u000eu\u0015`\u001amV{\u0018w\u0013"))
                  .toString()
            );
         }
      }

      if (this.spr_u203C_ < this.spr_u201D_.spr_u2021_.spr_u322D__u20DF__u2534_/* $VF was: spr㈭⃟┴ */().size()) {
         sprwmp sprwmp = new sprwmp(this.spr_u201D_, this.spr_u203C_ + 1, sprecq);
         sprjga sprjga;
         sprkaq sprkaqx = (sprjga = this.spr_u201D_.spr_u2021_.spr_u322D__u20DF__u2534_/* $VF was: spr㈭⃟┴ */().get(this.spr_u203C_)).spr_u2013__u00AE_/* $VF was: spr–® */(sprwmp);
         if (sprwmp.spr_u2031_ != 1) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012M\b_\u0013Z\u0017\b\u0015F\bM\u000eK\u0019X\bG\u000e\b"))
                  .append(sprjga)
                  .append(sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Vy\u0003g\u00024\u0015u\u001axVd\u0004{\u0015q\u0013p^=Vq\u000eu\u0015`\u001amV{\u0018w\u0013"))
                  .toString()
            );
         } else if (sprkaqx == null) {
            throw new NullPointerException(
               new StringBuilder()
                  .insert(0, sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012M\b_\u0013Z\u0017\b\u0015F\bM\u000eK\u0019X\bG\u000e\b"))
                  .append(sprjga)
                  .append(sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u0004q\u0002a\u0004z\u0013pVz\u0003x\u001a"))
                  .toString()
            );
         } else {
            return sprkaqx;
         }
      } else {
         sprvqp.spr_u00A7__u2536_/* $VF was: spr§┶ */(this.spr_u201D_).spr_u322B__u20E1__u00AE_/* $VF was: spr㈫⃡® */(sprecq);
         sprvqp.spr_u2156__u2536_/* $VF was: spr⅖┶ */(this.spr_u201D_, sprecq);
         if (this.spr_u201D_.spr_u00A7__u2535_/* $VF was: spr§┵ */(sprecq) && sprecq.spr_u21C6__u00AE_/* $VF was: spr⇆® */() != null) {
            sprhla sprhla = sprvwp.spr_u2595__u252B_/* $VF was: spr▕┫ */(
               sprvqp.spr_u00A7__u2536_/* $VF was: spr§┶ */(this.spr_u201D_).spr_u2122__u00AE_/* $VF was: spr™® */(sprecq, sprecq.spr_u21C6__u00AE_/* $VF was: spr⇆® */().spr_u2592__u2536_/* $VF was: spr▒┶ */())
            );
            sprecq.spr_u21C6__u00AE_/* $VF was: spr⇆® */().spr_u2557__u2533_/* $VF was: spr╗┳ */(sprhla);
            sprhla.close();
         }

         sprkaq sprkaq;
         int i;
         if (((i = (sprkaq = sprvqp.spr_u2526__u2536_/* $VF was: spr┦┶ */(this.spr_u201D_)).spr_u2591__u2534_/* $VF was: spr░┴ */()) == 204 || i == 205)
            && sprkaq.spr_u21C6__u00AE_/* $VF was: spr⇆® */().spr_u2592__u2536_/* $VF was: spr▒┶ */() > 0L) {
            throw new ProtocolException(
               new StringBuilder()
                  .insert(0, sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("`(|,\b"))
                  .append(i)
                  .append(sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u001eu\u00124\u0018{\u00189\fq\u0004{VW\u0019z\u0002q\u0018`[X\u0013z\u0011`\u001e.V"))
                  .append(sprkaq.spr_u21C6__u00AE_/* $VF was: spr⇆® */().spr_u2592__u2536_/* $VF was: spr▒┶ */())
                  .toString()
            );
         } else {
            return sprkaq;
         }
      }
   }
}
