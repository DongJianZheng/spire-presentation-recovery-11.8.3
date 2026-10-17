package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdbl;
import com.spire.presentation.packages.sprdqp;
import com.spire.presentation.packages.sprhhj;
import com.spire.presentation.packages.sprirk;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprvv;
import com.spire.presentation.packages.sprwzk;
import com.spire.presentation.packages.sprzu;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class sprxvk extends FilterOutputStream {
   private byte[] spr_u2020_;
   private sprzu spr_u2026_;
   private final byte[] spr_u203C_;
   private sprvv spr_u201D_;
   private sprirk spr_u2031_;

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2542__uFE3C_/* $VF was: spr╂︼ */(j, false);
      if (this.spr_u2031_ != null) {
         int k;
         if ((k = this.spr_u2031_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, this.spr_u2020_, 0)) != 0) {
            this.out.write(this.spr_u2020_, 0, k);
            return;
         }
      } else if (this.spr_u2026_ != null) {
         int l;
         if ((l = this.spr_u2026_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, this.spr_u2020_, 0)) != 0) {
            this.out.write(this.spr_u2020_, 0, l);
            return;
         }
      } else {
         this.spr_u201D_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, this.spr_u2020_, 0);
         this.out.write(this.spr_u2020_, 0, j);
      }
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u203C_[0] = (byte)i;
      if (this.spr_u201D_ != null) {
         this.out.write(this.spr_u201D_.spr_u2536_/* $VF was: spr┶ */((byte)i));
      } else {
         this.write(this.spr_u203C_, 0, 1);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void close() throws java.io.IOException {
      this.spr_u2542__uFE3C_((int)(0), (boolean)(((1 & 1) != 0)));
      java.lang.Object recoveredValue0 = null;
      com.spire.presentation.packages.sprwzk recoveredValue46;
      tryExitrecoveredValue1: {
tryExitrecoveredValue2: {
try {
         com.spire.presentation.packages.sprirk recoveredValue3 = ((com.spire.presentation.packages.sprxvk)(this)).spr_u2031_;
         if (recoveredValue3 == null) {
            com.spire.presentation.packages.sprzu recoveredValue4 = ((com.spire.presentation.packages.sprxvk)(this)).spr_u2026_;
            if (recoveredValue4 == null) {
               com.spire.presentation.packages.sprvv recoveredValue5 = ((com.spire.presentation.packages.sprxvk)(this)).spr_u201D_;
               if (recoveredValue5 == null) {
                  recoveredValue46 = (com.spire.presentation.packages.sprwzk)((com.spire.presentation.packages.sprwzk)(recoveredValue0));
                  break tryExitrecoveredValue2;
               } else {
                  com.spire.presentation.packages.sprvv recoveredValue7 = ((com.spire.presentation.packages.sprxvk)(this)).spr_u201D_;
                  ((com.spire.presentation.packages.sprvv)(recoveredValue7)).spr_u2504_();
                  
                  break tryExitrecoveredValue1;
               }
            } else {
               com.spire.presentation.packages.sprzu recoveredValue9 = ((com.spire.presentation.packages.sprxvk)(this)).spr_u2026_;
               byte[] recoveredValue10 = ((com.spire.presentation.packages.sprxvk)(this)).spr_u2020_;
               int recoveredValue11 = ((com.spire.presentation.packages.sprzu)(recoveredValue9)).spr_u257E_((byte[])(recoveredValue10), (int)(0));
               int recoveredValue12 = recoveredValue11;
               if (recoveredValue11 == 0) {
                  recoveredValue46 = (com.spire.presentation.packages.sprwzk)((com.spire.presentation.packages.sprwzk)(recoveredValue0));
                  break tryExitrecoveredValue2;
               } else {
                  java.io.OutputStream recoveredValue14 = super.out;
                  byte[] recoveredValue15 = ((com.spire.presentation.packages.sprxvk)(this)).spr_u2020_;
                  ((java.io.OutputStream)(recoveredValue14)).write((byte[])(recoveredValue15), (int)(0), (int)(recoveredValue12));
                  recoveredValue46 = (com.spire.presentation.packages.sprwzk)((com.spire.presentation.packages.sprwzk)(recoveredValue0));
                  break tryExitrecoveredValue2;
               }
            }
         } else {
            com.spire.presentation.packages.sprirk recoveredValue17 = ((com.spire.presentation.packages.sprxvk)(this)).spr_u2031_;
            byte[] recoveredValue18 = ((com.spire.presentation.packages.sprxvk)(this)).spr_u2020_;
            int recoveredValue19 = ((com.spire.presentation.packages.sprirk)(recoveredValue17)).spr_u257E_((byte[])(recoveredValue18), (int)(0));
            int recoveredValue20 = recoveredValue19;
            if (recoveredValue19 == 0) {
               recoveredValue46 = (com.spire.presentation.packages.sprwzk)((com.spire.presentation.packages.sprwzk)(recoveredValue0));
               break tryExitrecoveredValue2;
            } else {
               java.io.OutputStream recoveredValue22 = super.out;
               byte[] recoveredValue23 = ((com.spire.presentation.packages.sprxvk)(this)).spr_u2020_;
               ((java.io.OutputStream)(recoveredValue22)).write((byte[])(recoveredValue23), (int)(0), (int)(recoveredValue20));
               recoveredValue46 = (com.spire.presentation.packages.sprwzk)((com.spire.presentation.packages.sprwzk)(recoveredValue0));
               break tryExitrecoveredValue2;
            }
         }
      } catch (com.spire.presentation.packages.sprull recoveredValue25) {
         com.spire.presentation.packages.sprdbl recoveredValue29 = new com.spire.presentation.packages.sprdbl((java.lang.String)((com.spire.presentation.packages.sprhhj.spr_u2156__u201C_((java.lang.String)(("!\u0013\u0016\u000e\u0016A\u0002\b\n\u0000\b\b\u0017\b\n\u0006D\u0002\r\u0011\f\u0004\u0016A\u0000\u0000\u0010\u0000"))))), (java.lang.Throwable)(recoveredValue25));
         com.spire.presentation.packages.sprdbl recoveredValue30 = recoveredValue29;
         java.io.IOException recoveredValue37;
         java.io.IOException recoveredValue38;
         tryExitrecoveredValue31: {
   try {
            ((com.spire.presentation.packages.sprxvk)(this)).flush();
            java.io.OutputStream recoveredValue32 = super.out;
            ((java.io.OutputStream)(recoveredValue32)).close();
            recoveredValue37 = (java.io.IOException)(recoveredValue30);
   recoveredValue38 = (java.io.IOException)(recoveredValue30);
            break tryExitrecoveredValue31;
         } catch (java.io.IOException recoveredValue34) {
            if (recoveredValue30 != null) {
               recoveredValue37 = (java.io.IOException)(recoveredValue30);
   recoveredValue38 = (java.io.IOException)(recoveredValue30);
               break tryExitrecoveredValue31;
            } else {
               recoveredValue37 = (java.io.IOException)(recoveredValue34);
   recoveredValue38 = (java.io.IOException)(recoveredValue34);
               break tryExitrecoveredValue31;
            }
         }
         }
         if (!(recoveredValue38 == null)) {
            throw recoveredValue37;
         }
         return;
      } catch (java.lang.Exception recoveredValue39) {
         com.spire.presentation.packages.sprwzk recoveredValue43 = new com.spire.presentation.packages.sprwzk((java.lang.String)((com.spire.presentation.packages.sprdqp.spr_u2156__u201C_((java.lang.String)(("\u001e:)')h8$4;2&<h(<)-:%ah"))))), (java.lang.Throwable)(recoveredValue39));
         com.spire.presentation.packages.sprwzk recoveredValue44 = recoveredValue43;
         recoveredValue46 = (com.spire.presentation.packages.sprwzk)(recoveredValue44);
         break tryExitrecoveredValue2;
      }
      }
      java.io.IOException recoveredValue56;
      java.io.IOException recoveredValue57;
      tryExitrecoveredValue47: {
try {
         ((com.spire.presentation.packages.sprxvk)(this)).flush();
         java.io.OutputStream recoveredValue48 = super.out;
         ((java.io.OutputStream)(recoveredValue48)).close();
         recoveredValue56 = (java.io.IOException)(recoveredValue46);
recoveredValue57 = (java.io.IOException)(recoveredValue46);
         break tryExitrecoveredValue47;
      } catch (java.io.IOException recoveredValue50) {
         java.io.IOException recoveredValue54;
         joinrecoveredValue51: {
   if (recoveredValue46 != null) {
            recoveredValue54 = (java.io.IOException)(recoveredValue46);
            break joinrecoveredValue51;
         } else {
            recoveredValue54 = (java.io.IOException)(recoveredValue50);
            break joinrecoveredValue51;
         }
         }
         recoveredValue56 = (java.io.IOException)(recoveredValue54);
recoveredValue57 = (java.io.IOException)(recoveredValue54);
         break tryExitrecoveredValue47;
      }
      }
      if (!(recoveredValue57 == null)) {
         throw recoveredValue56;
      }
      return;

      }
      java.io.IOException recoveredValue67;
      java.io.IOException recoveredValue68;
      tryExitrecoveredValue58: {
try {
         ((com.spire.presentation.packages.sprxvk)(this)).flush();
         java.io.OutputStream recoveredValue59 = super.out;
         ((java.io.OutputStream)(recoveredValue59)).close();
         recoveredValue67 = (java.io.IOException)((java.io.IOException)(recoveredValue0));
recoveredValue68 = (java.io.IOException)((java.io.IOException)(recoveredValue0));
         break tryExitrecoveredValue58;
      } catch (java.io.IOException recoveredValue61) {
         java.io.IOException recoveredValue65;
         joinrecoveredValue62: {
   if (recoveredValue0 != null) {
            recoveredValue65 = (java.io.IOException)((java.io.IOException)(recoveredValue0));
            break joinrecoveredValue62;
         } else {
            recoveredValue65 = (java.io.IOException)(recoveredValue61);
            break joinrecoveredValue62;
         }
         }
         recoveredValue67 = (java.io.IOException)(recoveredValue65);
recoveredValue68 = (java.io.IOException)(recoveredValue65);
         break tryExitrecoveredValue58;
      }
      }
      if (!(recoveredValue68 == null)) {
         throw recoveredValue67;
      }
      return;

   }

   public sprxvk(OutputStream outputstream, sprvv sprvv) {
      super(outputstream);
      byte[] abyte = new byte[1];
      boolean flag = true;
      this.spr_u203C_ = abyte;
      this.spr_u201D_ = sprvv;
   }

   public sprxvk(OutputStream outputstream, sprzu sprzu) {
      super(outputstream);
      byte[] abyte = new byte[1];
      boolean flag = true;
      this.spr_u203C_ = abyte;
      this.spr_u2026_ = sprzu;
   }

   public sprxvk(OutputStream outputstream, sprirk sprirk) {
      super(outputstream);
      byte[] abyte = new byte[1];
      boolean flag = true;
      this.spr_u203C_ = abyte;
      this.spr_u2031_ = sprirk;
   }

   @Override
   public void write(byte[] abyte) throws IOException {
      this.write(abyte, 0, abyte.length);
   }

   @Override
   public void flush() throws IOException {
      this.out.flush();
   }



   private /* synthetic */ void spr_u2542__uFE3C_(int arg0, boolean arg1) {
      int size = arg0;
      if (arg1) {
         if (this.spr_u2031_ != null) {
            size = this.spr_u2031_.spr_u2584__uFEFF__u2014_(arg0);
         } else if (this.spr_u2026_ != null) {
            size = this.spr_u2026_.spr_u2584__uFEFF__u2014_(arg0);
         }
      } else if (this.spr_u2031_ != null) {
         size = this.spr_u2031_.spr_u2538__uFEFF__u2014_(arg0);
      } else if (this.spr_u2026_ != null) {
         size = this.spr_u2026_.spr_u2538__uFEFF__u2014_(arg0);
      }
      if (this.spr_u2020_ == null || this.spr_u2020_.length < size) {
         this.spr_u2020_ = new byte[size];
      }
   }
}
