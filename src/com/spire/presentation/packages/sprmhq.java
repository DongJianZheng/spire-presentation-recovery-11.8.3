package com.spire.presentation.packages;


import com.spire.presentation.packages.spraba;
import com.spire.presentation.packages.sprggq;
import com.spire.presentation.packages.sprhfq;
import com.spire.presentation.packages.sprnda;
import com.spire.presentation.packages.sprndq;
import com.spire.presentation.packages.sprnja;
import com.spire.presentation.packages.sprpja;
import com.spire.presentation.packages.sprrbq;
import com.spire.presentation.packages.sprvaa;
import com.spire.presentation.packages.sprvyp;
import com.spire.presentation.packages.sprwiq;
import com.spire.presentation.packages.sprwzp;
import com.spire.presentation.packages.sprxdq;
import com.spire.presentation.packages.sprybq;
import java.io.IOException;

public final class sprmhq<T> extends sprhfq<T> {
   private final sprvaa spr_u201C_;
   public final sprxdq spr_u2018_;
   private final sprwiq<T> spr_u2020_;
   private final sprybq spr_u2026_ = new sprybq(this, null);
   private final sprnja<T> spr_u203C_;
   private final sprpja<T> spr_u201D_;
   private sprhfq<T> spr_u2031_;

   public static sprvaa spr_u25CD__u2532_/* $VF was: spr◍┲ */(sprwiq<?> sprwiq, Object object) {
      return new sprvyp(object, sprwiq, false, null);
   }

   public static sprvaa spr_u2243__u2532_/* $VF was: spr≃┲ */(sprwiq<?> sprwiq, Object object) {
      boolean flag = sprwiq.spr_u2583_/* $VF was: spr▃ */() == sprwiq.spr_u253B__u2530_/* $VF was: spr┻┰ */();
      return new sprvyp(object, sprwiq, flag, null);
   }

   @Override
   public void spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp sprwzp, T object) throws IOException {
      if (this.spr_u201D_ == null) {
         this.spr_u2580__u252B_/* $VF was: spr▀┫ */().spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp, (T)object);
      } else if (object == null) {
         sprwzp.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      } else {
         sprggq.spr_u2242__u2532_/* $VF was: spr≂┲ */(this.spr_u201D_.spr_u250A__u00AE_/* $VF was: spr┊® */((T)object, this.spr_u2020_.spr_u2583_/* $VF was: spr▃ */(), this.spr_u2026_), sprwzp);
      }
   }

   @Override
   public T spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      if (this.spr_u203C_ == null) {
         return this.spr_u2580__u252B_/* $VF was: spr▀┫ */().spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq);
      }

      sprrbq sprrbq;
      return (sprrbq = sprggq.spr_u251E__u2532_/* $VF was: spr┞┲ */(sprndq)).spr_u2586__u2531_/* $VF was: spr▆┱ */()
         ? null
         : this.spr_u203C_.spr_u3181__u00AE_/* $VF was: sprㆁ® */(sprrbq, this.spr_u2020_.spr_u2583_/* $VF was: spr▃ */(), this.spr_u2026_);
   }

   public sprmhq(sprpja<T> sprpja, sprnja<T> sprnja, sprxdq sprxdq, sprwiq<T> sprwiq, sprvaa sprvaa) {
      this.spr_u201D_ = sprpja;
      this.spr_u203C_ = sprnja;
      this.spr_u2018_ = sprxdq;
      this.spr_u2020_ = sprwiq;
      this.spr_u201C_ = sprvaa;
   }

   public static sprvaa spr_u2026__u2531_/* $VF was: spr…┱ */(Class<?> oclass, Object object) {
      return new sprvyp(object, null, false, oclass);
   }

   private /* synthetic */ sprhfq<T> spr_u2580__u252B_() {
        sprhfq<T> sprhfq2 = this.spr_u2031_;
        if (sprhfq2 != null) {
            return sprhfq2;
        }
        sprmhq sprmhq2 = this;
        sprmhq2.spr_u2031_ = sprmhq2.spr_u2018_.spr_u253A__u2530_(sprmhq2.spr_u201C_, this.spr_u2020_);
        return sprmhq2.spr_u2031_;
    }
}
