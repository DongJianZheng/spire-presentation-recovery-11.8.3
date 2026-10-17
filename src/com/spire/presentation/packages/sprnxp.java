package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;

public final class sprnxp implements sprhla {
   public final sprwda spr_u203C_;
   public final sprhrp spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public sprhla spr_u2536__u00AE_/* $VF was: spr┶® */(int i) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprlaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("$'(8\"/"));
      }

      this.spr_u201D_.spr_u2536__u00AE_/* $VF was: spr┶® */(i);
      return this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   @Override
   public sprhla spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprqzfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<.01:&"));
      }

      this.spr_u201D_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
      return this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   @Override
   public sprhla spr_u2042__u00AE_/* $VF was: spr⁂® */(String s, Charset charset) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprlaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("$'(8\"/"));
      }

      this.spr_u201D_.spr_u2042__u00AE_/* $VF was: spr⁂® */(s, charset);
      return this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   @Override
   public sprhla spr_u2592__u00A9_/* $VF was: spr▒© */(int i) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprqzfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<.01:&"));
      }

      this.spr_u201D_.spr_u2592__u00A9_/* $VF was: spr▒© */(i);
      return this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   @Override
   public OutputStream spr_u2520__u00AE_/* $VF was: spr┠® */() {
      return new sprvsp(this);
   }

   @Override
   public sprhla spr_u2510__u00AE_/* $VF was: spr┐® */(sprrca sprrca, long i) throws IOException {
      long k = i;

      while (k > 0L) {
         long j;
         if ((j = sprrca.spr_u251F__u00A9_/* $VF was: spr┟© */(this.spr_u201D_, i)) == -1L) {
            throw new EOFException();
         }

         k = i -= j;
         this.spr_u2500__u00AE_/* $VF was: spr─® */();
      }

      return this;
   }

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return this.spr_u203C_.spr_u2527__u00A9_/* $VF was: spr┧© */();
   }

   @Override
   public long spr_u2579__u00AE_/* $VF was: spr╹® */(sprrca sprrca) throws IOException {
      if (sprrca == null) {
         throw new IllegalArgumentException(sprlaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("4$29$.gvzk)>+'"));
      }

      long i = 0L;
      sprrca sprrcax = sprrca;

      long j;
      while ((j = sprrcax.spr_u251F__u00A9_/* $VF was: spr┟© */(this.spr_u201D_, 2048L)) != -1L) {
         i += j;
         sprrcax = sprrca;
         this.spr_u2500__u00AE_/* $VF was: spr─® */();
      }

      return i;
   }

   @Override
   public sprhla spr_u2500__u00AE_/* $VF was: spr─® */() throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprqzfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<.01:&"));
      }

      long i;
      if ((i = this.spr_u201D_.spr_u3028__u252B_/* $VF was: spr〨┫ */()) > 0L) {
         this.spr_u203C_.spr_u00A7__u2122_/* $VF was: spr§™ */(this.spr_u201D_, i);
      }

      return this;
   }

   @Override
   public void flush() throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprlaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("$'(8\"/"));
      }

      if (this.spr_u201D_.spr_u2031_ > 0L) {
         this.spr_u203C_.spr_u00A7__u2122_/* $VF was: spr§™ */(this.spr_u201D_, this.spr_u201D_.spr_u2031_);
      }

      this.spr_u203C_.flush();
   }

   @Override
   public sprhla spr_u2023__u00AE_/* $VF was: spr‣® */(int i) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprqzfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<.01:&"));
      }

      this.spr_u201D_.spr_u2023__u00AE_/* $VF was: spr‣® */(i);
      return this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   @Override
   public sprhla spr_u201D__u2122_/* $VF was: spr”™ */(String s, int i, int j, Charset charset) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprlaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("$'(8\"/"));
      }

      this.spr_u201D_.spr_u201D__u2122_/* $VF was: spr”™ */(s, i, j, charset);
      return this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   @Override
   public sprhla spr_u25A1__u00A9_/* $VF was: spr□© */(byte[] abyte) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprqzfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<.01:&"));
      }

      this.spr_u201D_.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
      return this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   public sprnxp(sprwda sprwda) {
      this(sprwda, new sprhrp());
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, sprlaq.spr_u2156__u201C_/* $VF was: spr⅖“ */(")2-!.5c")).append(this.spr_u203C_).append(")").toString();
   }

   @Override
   public sprhla spr_u2022__u00AE_/* $VF was: spr•® */(int i) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprqzfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<.01:&"));
      }

      this.spr_u201D_.spr_u2022__u00AE_/* $VF was: spr•® */(i);
      return this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   @Override
   public sprhla spr_u2542__u00AE_/* $VF was: spr╂® */(long i) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprlaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("$'(8\"/"));
      }

      this.spr_u201D_.spr_u2542__u00AE_/* $VF was: spr╂® */(i);
      return this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   @Override
   public sprhla spr_u2511__u00AE_/* $VF was: spr┑® */(int i) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprqzfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<.01:&"));
      }

      this.spr_u201D_.spr_u2511__u00AE_/* $VF was: spr┑® */(i);
      return this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   @Override
   public void spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp sprhrp, long i) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprlaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("$'(8\"/"));
      }

      this.spr_u201D_.spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp, i);
      this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   @Override
   public sprhla spr_u25A8__u00AE_/* $VF was: spr▨® */() throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprqzfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<.01:&"));
      }

      long i;
      if ((i = this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */()) > 0L) {
         this.spr_u203C_.spr_u00A7__u2122_/* $VF was: spr§™ */(this.spr_u201D_, i);
      }

      return this;
   }

   @Override
   public sprhla spr_u2046__u00AE_/* $VF was: spr⁆® */(long i) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprlaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("$'(8\"/"));
      }

      this.spr_u201D_.spr_u2046__u00AE_/* $VF was: spr⁆® */(i);
      return this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   @Override
   public sprhla spr_u250D__u00AE_/* $VF was: spr┍® */(String s) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprqzfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<.01:&"));
      }

      this.spr_u201D_.spr_u250D__u00AE_/* $VF was: spr┍® */(s);
      return this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   @Override
   public sprhla spr_u2546__u00AE_/* $VF was: spr╆® */(String s, int i, int j) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprlaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("$'(8\"/"));
      }

      this.spr_u201D_.spr_u2546__u00AE_/* $VF was: spr╆® */(s, i, j);
      return this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   @Override
   public sprhrp spr_u2476__u00AC_/* $VF was: spr⑶¬ */() {
      return this.spr_u201D_;
   }

   @Override
   public void close() throws IOException {
      if (!this.spr_u2031_) {
         Throwable throwable = null;

         try {
            if (this.spr_u201D_.spr_u2031_ > 0L) {
               this.spr_u203C_.spr_u00A7__u2122_/* $VF was: spr§™ */(this.spr_u201D_, this.spr_u201D_.spr_u2031_);
            }
         } catch (Throwable throwable1) {
            throwable = throwable1;
         }

         sprnxp sprnxp;
         label35: {
            try {
               this.spr_u203C_.close();
            } catch (Throwable throwable2) {
               if (throwable == null) {
                  throwable = throwable2;
               }

               sprnxp = this;
               break label35;
            }

            sprnxp = this;
         }

         sprnxp.spr_u2031_ = true;
         if (throwable != null) {
            sprdtp.spr_u2505__u252B_/* $VF was: spr┅┫ */(throwable);
         }
      }
   }

   @Override
   public sprhla spr_u2242__u00AE_/* $VF was: spr≂® */(long i) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprqzfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<.01:&"));
      }

      this.spr_u201D_.spr_u2242__u00AE_/* $VF was: spr≂® */(i);
      return this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   @Override
   public sprhla spr_u2541__u00AE_/* $VF was: spr╁® */(long i) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprlaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("$'(8\"/"));
      }

      this.spr_u201D_.spr_u2541__u00AE_/* $VF was: spr╁® */(i);
      return this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   @Override
   public sprhla spr_u00AE__u00AE_/* $VF was: spr®® */(sprvrp sprvrp) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprqzfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<.01:&"));
      }

      this.spr_u201D_.spr_u00AE__u00AE_/* $VF was: spr®® */(sprvrp);
      return this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   public sprnxp(sprwda sprwda, sprhrp sprhrp) {
      if (sprwda == null) {
         throw new IllegalArgumentException(sprlaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\") gvzk)>+'"));
      }

      this.spr_u201D_ = sprhrp;
      this.spr_u203C_ = sprwda;
   }

   @Override
   public sprhla spr_u251A__u00AE_/* $VF was: spr┚® */(int i) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprqzfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<.01:&"));
      }

      this.spr_u201D_.spr_u251A__u00AE_/* $VF was: spr┚® */(i);
      return this.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   public static boolean spr_u25A4__u252B_(sprnxp arg0) {
      return arg0.spr_u2031_;
   }
}
