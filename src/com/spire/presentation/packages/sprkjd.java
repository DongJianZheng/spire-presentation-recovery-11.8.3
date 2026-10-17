package com.spire.presentation.packages;


import com.spire.presentation.packages.sprmaaa;
import com.spire.presentation.packages.sprphd;
import com.spire.presentation.packages.sprpj;
import com.spire.presentation.packages.sprpjd;
import com.spire.presentation.packages.sprqed;
import com.spire.presentation.packages.sprqk;
import com.spire.presentation.packages.sprwzq;
import com.spire.presentation.packages.sprxdd;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class sprkjd extends FilterOutputStream {
   private sprqk spr_u2020_;
   private sprpj spr_u2026_;
   private sprxdd spr_u203C_;
   private byte[] spr_u201D_;
   private final byte[] spr_u2031_;

   @Override
   public void write(byte[] abyte) throws IOException {
      this.write(abyte, 0, abyte.length);
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u2031_[0] = (byte)i;
      if (this.spr_u2020_ != null) {
         this.out.write(this.spr_u2020_.spr_u2536_/* $VF was: spr┶ */((byte)i));
      } else {
         this.write(this.spr_u2031_, 0, 1);
      }
   }

   @Override
   public void flush() throws IOException {
      this.out.flush();
   }

   public sprkjd(OutputStream outputstream, sprxdd sprxdd) {
      super(outputstream);
      byte[] abyte = new byte[1];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u203C_ = sprxdd;
   }

   public sprkjd(OutputStream outputstream, sprpj sprpj) {
      super(outputstream);
      byte[] abyte = new byte[1];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u2026_ = sprpj;
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2542__uFE3C_/* $VF was: spr╂︼ */(j, false);
      if (this.spr_u203C_ != null) {
         int k;
         if ((k = this.spr_u203C_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, this.spr_u201D_, 0)) != 0) {
            this.out.write(this.spr_u201D_, 0, k);
            return;
         }
      } else if (this.spr_u2026_ != null) {
         int l;
         if ((l = this.spr_u2026_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, this.spr_u201D_, 0)) != 0) {
            this.out.write(this.spr_u201D_, 0, l);
            return;
         }
      } else {
         this.spr_u2020_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, this.spr_u201D_, 0);
         this.out.write(this.spr_u201D_, 0, j);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void close() throws java.io.IOException {
      this.spr_u2542__uFE3C_((int)(0), (boolean)(((1 & 1) != 0)));
      java.lang.Object recoveredValue0 = null;
      int recoveredValue43;
      com.spire.presentation.packages.sprqed recoveredValue44;
      tryExitrecoveredValue1: {
tryExitrecoveredValue2: {
try {
         com.spire.presentation.packages.sprxdd recoveredValue3 = ((com.spire.presentation.packages.sprkjd)(this)).spr_u203C_;
         if (recoveredValue3 == null) {
            com.spire.presentation.packages.sprpj recoveredValue4 = ((com.spire.presentation.packages.sprkjd)(this)).spr_u2026_;
            if (recoveredValue4 == null) {
               recoveredValue44 = (com.spire.presentation.packages.sprqed)((com.spire.presentation.packages.sprqed)(recoveredValue0));
               break tryExitrecoveredValue2;
            } else {
               com.spire.presentation.packages.sprpj recoveredValue6 = ((com.spire.presentation.packages.sprkjd)(this)).spr_u2026_;
               byte[] recoveredValue7 = ((com.spire.presentation.packages.sprkjd)(this)).spr_u201D_;
               int recoveredValue8 = ((com.spire.presentation.packages.sprpj)(recoveredValue6)).spr_u257E_((byte[])(recoveredValue7), (int)(0));
               int recoveredValue9 = recoveredValue8;
               if (recoveredValue8 == 0) {
                  recoveredValue44 = (com.spire.presentation.packages.sprqed)((com.spire.presentation.packages.sprqed)(recoveredValue0));
                  break tryExitrecoveredValue2;
               } else {
                  java.io.OutputStream recoveredValue11 = super.out;
                  byte[] recoveredValue12 = ((com.spire.presentation.packages.sprkjd)(this)).spr_u201D_;
                  ((java.io.OutputStream)(recoveredValue11)).write((byte[])(recoveredValue12), (int)(0), (int)(recoveredValue9));
                  recoveredValue43 = (int)(recoveredValue9);
                  break tryExitrecoveredValue1;
               }
            }
         } else {
            com.spire.presentation.packages.sprxdd recoveredValue14 = ((com.spire.presentation.packages.sprkjd)(this)).spr_u203C_;
            byte[] recoveredValue15 = ((com.spire.presentation.packages.sprkjd)(this)).spr_u201D_;
            int recoveredValue16 = ((com.spire.presentation.packages.sprxdd)(recoveredValue14)).spr_u257E_((byte[])(recoveredValue15), (int)(0));
            int recoveredValue17 = recoveredValue16;
            if (recoveredValue16 == 0) {
               recoveredValue44 = (com.spire.presentation.packages.sprqed)((com.spire.presentation.packages.sprqed)(recoveredValue0));
               break tryExitrecoveredValue2;
            } else {
               java.io.OutputStream recoveredValue19 = super.out;
               byte[] recoveredValue20 = ((com.spire.presentation.packages.sprkjd)(this)).spr_u201D_;
               ((java.io.OutputStream)(recoveredValue19)).write((byte[])(recoveredValue20), (int)(0), (int)(recoveredValue17));
               recoveredValue44 = (com.spire.presentation.packages.sprqed)((com.spire.presentation.packages.sprqed)(recoveredValue0));
               break tryExitrecoveredValue2;
            }
         }
      } catch (com.spire.presentation.packages.sprpjd recoveredValue22) {
         com.spire.presentation.packages.sprphd recoveredValue26 = new com.spire.presentation.packages.sprphd((java.lang.String)((com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)((" ,\u00171\u0017~\u00037\u000b?\t7\u00167\u000b9E=\f.\r;\u0017~\u0001?\u0011?"))))), (java.lang.Throwable)(recoveredValue22));
         com.spire.presentation.packages.sprphd recoveredValue27 = recoveredValue26;
         java.io.IOException recoveredValue34;
         java.io.IOException recoveredValue35;
         tryExitrecoveredValue28: {
   try {
            ((com.spire.presentation.packages.sprkjd)(this)).flush();
            java.io.OutputStream recoveredValue29 = super.out;
            ((java.io.OutputStream)(recoveredValue29)).close();
            recoveredValue34 = (java.io.IOException)(recoveredValue27);
   recoveredValue35 = (java.io.IOException)(recoveredValue27);
            break tryExitrecoveredValue28;
         } catch (java.io.IOException recoveredValue31) {
            if (recoveredValue27 != null) {
               recoveredValue34 = (java.io.IOException)(recoveredValue27);
   recoveredValue35 = (java.io.IOException)(recoveredValue27);
               break tryExitrecoveredValue28;
            } else {
               recoveredValue34 = (java.io.IOException)(recoveredValue31);
   recoveredValue35 = (java.io.IOException)(recoveredValue31);
               break tryExitrecoveredValue28;
            }
         }
         }
         if (!(recoveredValue35 == null)) {
            throw recoveredValue34;
         }
         return;
      } catch (java.lang.Exception recoveredValue36) {
         com.spire.presentation.packages.sprqed recoveredValue40 = new com.spire.presentation.packages.sprqed((java.lang.String)((com.spire.presentation.packages.sprmaaa.spr_u2156__u201C_((java.lang.String)(("4w\u0003j\u0003%\u0012i\u001ev\u0018k\u0016%\u0002q\u0003`\u0010hK%"))))), (java.lang.Throwable)(recoveredValue36));
         com.spire.presentation.packages.sprqed recoveredValue41 = recoveredValue40;
         recoveredValue44 = (com.spire.presentation.packages.sprqed)(recoveredValue41);
         break tryExitrecoveredValue2;
      }
      }
      java.io.IOException recoveredValue54;
      java.io.IOException recoveredValue55;
      tryExitrecoveredValue45: {
try {
         ((com.spire.presentation.packages.sprkjd)(this)).flush();
         java.io.OutputStream recoveredValue46 = super.out;
         ((java.io.OutputStream)(recoveredValue46)).close();
         recoveredValue54 = (java.io.IOException)(recoveredValue44);
recoveredValue55 = (java.io.IOException)(recoveredValue44);
         break tryExitrecoveredValue45;
      } catch (java.io.IOException recoveredValue48) {
         java.io.IOException recoveredValue52;
         joinrecoveredValue49: {
   if (recoveredValue44 != null) {
            recoveredValue52 = (java.io.IOException)(recoveredValue44);
            break joinrecoveredValue49;
         } else {
            recoveredValue52 = (java.io.IOException)(recoveredValue48);
            break joinrecoveredValue49;
         }
         }
         recoveredValue54 = (java.io.IOException)(recoveredValue52);
recoveredValue55 = (java.io.IOException)(recoveredValue52);
         break tryExitrecoveredValue45;
      }
      }
      if (!(recoveredValue55 == null)) {
         throw recoveredValue54;
      }
      return;

      }
      java.io.IOException recoveredValue65;
      java.io.IOException recoveredValue66;
      tryExitrecoveredValue56: {
try {
         ((com.spire.presentation.packages.sprkjd)(this)).flush();
         java.io.OutputStream recoveredValue57 = super.out;
         ((java.io.OutputStream)(recoveredValue57)).close();
         recoveredValue65 = (java.io.IOException)((java.io.IOException)(recoveredValue0));
recoveredValue66 = (java.io.IOException)((java.io.IOException)(recoveredValue0));
         break tryExitrecoveredValue56;
      } catch (java.io.IOException recoveredValue59) {
         java.io.IOException recoveredValue63;
         joinrecoveredValue60: {
   if (recoveredValue0 != null) {
            recoveredValue63 = (java.io.IOException)((java.io.IOException)(recoveredValue0));
            break joinrecoveredValue60;
         } else {
            recoveredValue63 = (java.io.IOException)(recoveredValue59);
            break joinrecoveredValue60;
         }
         }
         recoveredValue65 = (java.io.IOException)(recoveredValue63);
recoveredValue66 = (java.io.IOException)(recoveredValue63);
         break tryExitrecoveredValue56;
      }
      }
      if (!(recoveredValue66 == null)) {
         throw recoveredValue65;
      }
      return;

   }

   public sprkjd(OutputStream outputstream, sprqk sprqk) {
      super(outputstream);
      byte[] abyte = new byte[1];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u2020_ = sprqk;
   }



   private /* synthetic */ void spr_u2542__uFE3C_(int arg0, boolean arg1) {
      int size = arg0;
      if (arg1) {
         if (this.spr_u203C_ != null) {
            size = this.spr_u203C_.spr_u2584__uFEFF__u2014_(arg0);
         } else if (this.spr_u2026_ != null) {
            size = this.spr_u2026_.spr_u2584__uFEFF__u2014_(arg0);
         }
      } else if (this.spr_u203C_ != null) {
         size = this.spr_u203C_.spr_u2538__uFEFF__u2014_(arg0);
      } else if (this.spr_u2026_ != null) {
         size = this.spr_u2026_.spr_u2538__uFEFF__u2014_(arg0);
      }
      if (this.spr_u201D_ == null || this.spr_u201D_.length < size) {
         this.spr_u201D_ = new byte[size];
      }
   }
}
