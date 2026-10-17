package com.spire.presentation.packages;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

public final class sprqfq extends sprwzp {
   private static final Writer spr_u2020_ = new spruaq();
   private final List<sprrbq> spr_u2026_ = new ArrayList<>();
   private static final sprpcq spr_u203C_ = new sprpcq(sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZcV|\\k"));
   private String spr_u201D_;
   private sprrbq spr_u2031_ = sprqiq.spr_u2031_;

   @Override
   public sprwzp spr_u2533__u2532_/* $VF was: spr┳┲ */(boolean i) throws IOException {
      this.spr_u25A0__u2532_/* $VF was: spr■┲ */(new sprpcq(Boolean.valueOf((boolean)i)));
      return this;
   }

   @Override
   public sprwzp spr_u2554__u2532_/* $VF was: spr╔┲ */() throws IOException {
      sprcjq sprcjq = new sprcjq();
      this.spr_u25A0__u2532_/* $VF was: spr■┲ */(sprcjq);
      this.spr_u2026_.add(sprcjq);
      return this;
   }

   public sprrbq spr_u2500_/* $VF was: spr─ */() {
      if (!this.spr_u2026_.isEmpty()) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("nO[RHCNS\u000bXER\u000b}xxe\u0017N[NZNY_\u0017IB_\u0017\\VX\u0017"))
               .append(this.spr_u2026_)
               .toString()
         );
      } else {
         return this.spr_u2031_;
      }
   }

   @Override
   public sprwzp spr_u2102__u2532_/* $VF was: sprℂ┲ */() throws IOException {
      if (this.spr_u2026_.isEmpty() || this.spr_u201D_ != null) {
         throw new IllegalStateException();
      } else if (this.spr_u2579__u2506_/* $VF was: spr╹┆ */() instanceof spruzp) {
         this.spr_u2026_.remove(this.spr_u2026_.size() - 1);
         return this;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public sprwzp spr_u2019__u2532_/* $VF was: spr’┲ */(Number number) throws IOException {
      if (number == null) {
         return this.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      } else {
         double d0;
         if (this.spr_u2157__u2532_/* $VF was: spr⅗┲ */() || !Double.isNaN(d0 = number.doubleValue()) && !Double.isInfinite(d0)) {
            this.spr_u25A0__u2532_/* $VF was: spr■┲ */(new sprpcq(number));
            return this;
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("}xxe\u0017MXYUBSX\u0017eVe\u0017JYO\u0017BYM^E^_^ND\u0011\u0017"))
                  .append(number)
                  .toString()
            );
         }
      }
   }

   @Override
   public sprwzp spr_u2541__u2532_/* $VF was: spr╁┲ */(Boolean obool) throws IOException {
      if (obool == null) {
         return this.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      }

      this.spr_u25A0__u2532_/* $VF was: spr■┲ */(new sprpcq(obool));
      return this;
   }

   @Override
   public sprwzp spr_u252D__u2532_/* $VF was: spr┭┲ */() throws IOException {
      spruzp spruzp = new spruzp();
      this.spr_u25A0__u2532_/* $VF was: spr■┲ */(spruzp);
      this.spr_u2026_.add(spruzp);
      return this;
   }

   public sprqfq() {
      super(spr_u2020_);
   }

   @Override
   public void flush() throws IOException {
   }

   @Override
   public sprwzp spr_u2109__u2532_/* $VF was: spr℉┲ */(String s) throws IOException {
      if (s == null) {
         throw new NullPointerException(sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("WnTj\u00192\u0004/WzUc"));
      } else if (this.spr_u2026_.isEmpty() || this.spr_u201D_ != null) {
         throw new IllegalStateException();
      } else if (this.spr_u2579__u2506_/* $VF was: spr╹┆ */() instanceof spruzp) {
         this.spr_u201D_ = s;
         return this;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public sprwzp spr_u2444__u2531_/* $VF was: spr⑄┱ */() throws IOException {
      if (this.spr_u2026_.isEmpty() || this.spr_u201D_ != null) {
         throw new IllegalStateException();
      } else if (this.spr_u2579__u2506_/* $VF was: spr╹┆ */() instanceof sprcjq) {
         this.spr_u2026_.remove(this.spr_u2026_.size() - 1);
         return this;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void close() throws IOException {
      if (!this.spr_u2026_.isEmpty()) {
         throw new IOException(sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("~ETDZ[[NCN\u0017OXHBFREC"));
      }

      this.spr_u2026_.add(spr_u203C_);
   }

   @Override
   public sprwzp spr_u2019__u2531_/* $VF was: spr’┱ */(String s) throws IOException {
      if (s == null) {
         return this.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      }

      this.spr_u25A0__u2532_/* $VF was: spr■┲ */(new sprpcq(s));
      return this;
   }

   @Override
   public sprwzp spr_u2521__u2532_/* $VF was: spr┡┲ */(long i) throws IOException {
      this.spr_u25A0__u2532_/* $VF was: spr■┲ */(new sprpcq(i));
      return this;
   }

   @Override
   public sprwzp spr_u215D__u2532_/* $VF was: spr⅝┲ */(double d0) throws IOException {
      if (this.spr_u2157__u2532_/* $VF was: spr⅗┲ */() || !Double.isNaN(d0) && !Double.isInfinite(d0)) {
         this.spr_u25A0__u2532_/* $VF was: spr■┲ */(new sprpcq(d0));
         return this;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ej@w/_`KmPkJ/wnw/Xa]/Pa_fWfMf\\|\u0003/")).append(d0).toString()
         );
      }
   }

   @Override
   public sprwzp spr_u2526__u232E_/* $VF was: spr┦⌮ */() throws IOException {
      this.spr_u25A0__u2532_/* $VF was: spr■┲ */(sprqiq.spr_u2031_);
      return this;
   }

   private sprrbq spr_u2579__u2506_() {
      return (sprrbq)this.spr_u2026_.get(this.spr_u2026_.size() - 1);
   }

   private void spr_u25A0__u2532_(sprrbq arg0) {
      if (this.spr_u201D_ == null) {
         if (this.spr_u2026_.isEmpty()) {
            this.spr_u2031_ = arg0;
         } else {
            sprrbq var2;
            if ((var2 = this.spr_u2579__u2506_()) instanceof sprcjq) {
               ((sprcjq)var2).spr_u251B__u2531_(arg0);
            } else {
               throw new IllegalStateException();
            }
         }
      } else {
         if (!arg0.spr_u2586__u2531_() || this.spr_u21C7__u2532_()) {
            ((spruzp)this.spr_u2579__u2506_()).spr_u215D__u2531_(this.spr_u201D_, arg0);
         }

         this.spr_u201D_ = null;
      }
   }
}
