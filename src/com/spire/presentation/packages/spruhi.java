package com.spire.presentation.packages;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;

public class spruhi extends sprmki implements sprjy {
   private spror spr_u233A_;
   private String spr_u222C_;
   private sprto spr_u2326_;
   private static final int spr_u2243_ = 512;
   private static final Class[] spr_u2327_;
   private int spr_u232B_ = -1;
   private String spr_u2339_;
   private sprkpk spr_u21A0_;
   private sprtxk spr_u233B_;
   private boolean spr_u224C_;
   private PBEParameterSpec spr_u232D_;
   private int spr_u222E_;
   private boolean spr_u232C_;
   private int spr_u224B_;
   private sprmr spr_u2042_;
   private int spr_u2030_ = 0;

   public spruhi(sprmr sprmr) {
      this.spr_u224C_ = true;
      this.spr_u232D_ = null;
      this.spr_u222C_ = null;
      this.spr_u2339_ = null;
      this.spr_u2042_ = sprmr;
      this.spr_u2326_ = new spriki(sprmr);
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      int k;
      if ((k = this.spr_u2326_.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0) {
         byte[] abyte3 = new byte[k];
         boolean flag = true;
         byte[] abyte1 = abyte3;
         int l;
         if ((l = this.spr_u2326_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, 0)) == 0) {
            return null;
         } else if (l != abyte1.length) {
            abyte3 = new byte[l];
            flag = true;
            byte[] abyte2 = abyte3;
            System.arraycopy(abyte1, 0, abyte2, 0, l);
            return abyte2;
         } else {
            return abyte1;
         }
      } else {
         this.spr_u2326_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, null, 0);
         return null;
      }
   }

   @Override
   public void engineUpdateAAD(byte[] abyte, int i, int j) {
      this.spr_u2326_.spr_uFE3C__uFEFF__u2014_/* $VF was: spr︼﻿— */(abyte, i, j);
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException {
      int l = 0;
      if (k + this.engineGetOutputSize(j) > abyte1.length) {
         throw new ShortBufferException(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\b(\r)\t|\u001f)\u001b:\u0018.](\u00123]/\u00153\u000f(]:\u0012.]5\u0013,\b(S"));
      }

      try {
         if (j != 0) {
            l = this.spr_u2326_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
         }

         return l + this.spr_u2326_.spr_u257E_/* $VF was: spr╾ */(abyte1, k + l);
      } catch (sprwjl sprwjl) {
         throw new IllegalBlockSizeException(sprwjl.getMessage());
      } catch (sprddl sprddl) {
         throw new IllegalBlockSizeException(sprddl.getMessage());
      }
   }

   static {
      Class[] aclass = new Class[6];
      boolean flag = true;
      aclass[0] = RC2ParameterSpec.class;
      aclass[1] = RC5ParameterSpec.class;
      aclass[2] = spruji.spr_u203C_;
      aclass[3] = sprprh.class;
      aclass[4] = IvParameterSpec.class;
      aclass[5] = PBEParameterSpec.class;
      spr_u2327_ = aclass;
   }

   public spruhi(spror spror) {
      this.spr_u224C_ = true;
      this.spr_u232D_ = null;
      this.spr_u222C_ = null;
      this.spr_u2339_ = null;
      this.spr_u2042_ = spror.spr_u2500_/* $VF was: spr─ */();
      this.spr_u233A_ = spror;
      this.spr_u2326_ = new spriki(spror.spr_u2500_/* $VF was: spr─ */());
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      if (k + this.spr_u2326_.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j) > abyte1.length) {
         throw new ShortBufferException(
            sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0015V\u0010W\u0014\u0002\u0002W\u0006D\u0005P@V\u000fM@Q\bM\u0012V@D\u000fP@K\u000eR\u0015VN")
         );
      }

      try {
         return this.spr_u2326_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
      } catch (sprddl sprddl) {
         throw new IllegalStateException(sprddl.toString());
      }
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      if (super.spr_u203C_ == null) {
         if (this.spr_u232D_ != null) {
            try {
               super.spr_u203C_ = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(this.spr_u222C_);
               super.spr_u203C_.init(this.spr_u232D_);
            } catch (Exception exception3) {
               return null;
            }

            return super.spr_u203C_;
         }

         if (this.spr_u233B_ != null) {
            spruhi spruhi;
            if (this.spr_u2042_ == null) {
               try {
                  super.spr_u203C_ = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(sprdl.spr_u2507_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                  super.spr_u203C_.init(new sprfvg(this.spr_u233B_.spr_u2587__u2013_/* $VF was: spr▇– */()).spr_u2018_/* $VF was: spr‘ */());
               } catch (Exception exception2) {
                  throw new RuntimeException(exception2.toString());
               }

               spruhi = this;
            } else {
               try {
                  super.spr_u203C_ = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u001f0"));
                  super.spr_u203C_.init(new sprsek(this.spr_u233B_.spr_u2587__u2013_/* $VF was: spr▇– */(), this.spr_u233B_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() / 8).spr_u2018_/* $VF was: spr‘ */());
               } catch (Exception exception1) {
                  throw new RuntimeException(exception1.toString());
               }

               spruhi = this;
            }

            return super.spr_u203C_;
         }

         if (this.spr_u21A0_ != null) {
            String s;
            if ((s = this.spr_u2326_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */()).indexOf(47) >= 0) {
               s = s.substring(0, s.indexOf(47));
            }

            try {
               super.spr_u203C_ = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(s);
               super.spr_u203C_.init(new IvParameterSpec(this.spr_u21A0_.spr_u252A_/* $VF was: spr┪ */()));
            } catch (Exception exception) {
               throw new RuntimeException(exception.toString());
            }

            return super.spr_u203C_;
         }
      }

      return super.spr_u203C_;
   }

   // Recovered from the descriptor (AlgorithmParameterSpec, sprbj) -> sprbj and matching CFR/Vineflower control flow.
   private sprbj spr_u21C6__u233E_(AlgorithmParameterSpec parameters, sprbj cipherParameters) {
      if (cipherParameters instanceof sprkpk) {
         sprbj baseParameters = ((sprkpk)cipherParameters).spr_u25D1_();
         if (parameters instanceof IvParameterSpec) {
            this.spr_u21A0_ = new sprkpk(baseParameters, ((IvParameterSpec)parameters).getIV());
            cipherParameters = this.spr_u21A0_;
            return this.spr_u21A0_;
         }

         if (parameters instanceof sprprh) {
            sprprh pbeParameters = (sprprh)parameters;
            cipherParameters = new sprjlk(cipherParameters, pbeParameters.spr_u251D__uFE34_());
            if (pbeParameters.spr_u252A_() != null && this.spr_u2030_ != 0) {
               this.spr_u21A0_ = new sprkpk(baseParameters, pbeParameters.spr_u252A_());
               cipherParameters = this.spr_u21A0_;
            }
         }
      } else {
         if (parameters instanceof IvParameterSpec) {
            this.spr_u21A0_ = new sprkpk(cipherParameters, ((IvParameterSpec)parameters).getIV());
            cipherParameters = this.spr_u21A0_;
            return this.spr_u21A0_;
         }

         if (parameters instanceof sprprh) {
            sprprh pbeParameters = (sprprh)parameters;
            cipherParameters = new sprjlk(cipherParameters, pbeParameters.spr_u251D__uFE34_());
            if (pbeParameters.spr_u252A_() != null && this.spr_u2030_ != 0) {
               cipherParameters = new sprkpk(cipherParameters, pbeParameters.spr_u252A_());
            }
         }
      }

      return cipherParameters;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      if (this.spr_u2042_ == null) {
         throw new NoSuchPaddingException(
            sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000eM@R\u0001F\u0004K\u000eE@Q\u0015R\u0010M\u0012V\u0005F@D\u000fP@V\bK\u0013\u0002\u0001N\u0007M\u0012K\u0014J\r"
            )
         );
      }

      String s1;
      if ((s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0013-\u001d9\u00184\u0012:"))) {
         if (this.spr_u2326_.spr_u253D__uFEFF__u2014_/* $VF was: spr┽﻿— */()) {
            this.spr_u2326_ = new spriki(new sprirk(this.spr_u2326_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */()));
         }
      } else if (!s1.equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("7k4j#v3"))
         && !s1.equals(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f)\u000f-\u001d9\u00184\u0012:"))
         && !s1.equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("a3\u00110c$f)l'"))) {
         this.spr_u232C_ = true;
         if (this.spr_u257B__u2031_/* $VF was: spr╻‱ */(this.spr_u2339_)) {
            throw new NoSuchPaddingException(
               sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "22\u0011%]\u0012\u0012\f\u001c8\u00195\u0013;]?\u001c2]>\u0018|\b/\u00188]+\u0014(\u0015|<\u0019<\u0018]1\u00128\u0018/S"
               )
            );
         }

         if (s1.equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("r+a3\u00170c$f)l'"))
            || s1.equals(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f6\u001f.k-\u001d9\u00184\u0012:"))) {
            this.spr_u2326_ = new spriki(this.spr_u2326_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */());
         } else if (s1.equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */(":g2m\"{4g0c$f)l'"))) {
            this.spr_u2326_ = new spriki(this.spr_u2326_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), new sprmwk());
         } else if (s1.equals(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u000f2mMmOj-\u001d9\u00184\u0012:"))
            || s1.equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */(")q/\u0013P\u0013R\u0014M\u00100c$f)l'"))) {
            this.spr_u2326_ = new spriki(this.spr_u2326_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), new sprjuk());
         } else if (s1.equals(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004DrOo-\u001d9\u00184\u0012:"))
            || s1.equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u001bR\u00110c$f)l'"))) {
            this.spr_u2326_ = new spriki(this.spr_u2326_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), new sprwqk());
         } else if (s1.equals(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015.\u0013JdLjPh-\u001d9\u00184\u0012:"))
            || s1.equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("k3mY\u0015Y\u0015M\u00130c$f)l'"))) {
            this.spr_u2326_ = new spriki(this.spr_u2326_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), new sprerk());
         } else if (s1.equals(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b?\u001f-\u001d9\u00184\u0012:"))) {
            this.spr_u2326_ = new spriki(this.spr_u2326_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */(), new sprhbl());
         } else {
            throw new NoSuchPaddingException(
               new StringBuilder()
                  .insert(0, sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0001F\u0004K\u000eE@"))
                  .append(s)
                  .append(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("])\u00137\u00133\n2S"))
                  .toString()
            );
         }
      } else {
         this.spr_u2326_ = new spriki(new sproyk(this.spr_u2326_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */()));
      }
   }

   @Override
   public byte[] engineGetIV() {
      if (this.spr_u233B_ != null) {
         return this.spr_u233B_.spr_u2587__u2013_/* $VF was: spr▇– */();
      } else {
         return this.spr_u21A0_ != null ? this.spr_u21A0_.spr_u252A_/* $VF was: spr┪ */() : null;
      }
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      if (this.spr_u2042_ == null) {
         throw new NoSuchAlgorithmException(
            sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u000f\u0002\rM\u0004G@Q\u0015R\u0010M\u0012V\u0005F@D\u000fP@V\bK\u0013\u0002\u0001N\u0007M\u0012K\u0014J\r")
         );
      }

      this.spr_u2339_ = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s);
      if (this.spr_u2339_.equals(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u001f?"))) {
         this.spr_u2030_ = 0;
         this.spr_u2326_ = new spriki(this.spr_u2042_);
      } else if (this.spr_u2339_.equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("#`#"))) {
         this.spr_u2030_ = this.spr_u2042_.spr_u257C_/* $VF was: spr╼ */();
         this.spr_u2326_ = new spriki(sprhqk.spr_u253E__u2447_/* $VF was: spr┾⑇ */(this.spr_u2042_));
      } else if (this.spr_u2339_.startsWith(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u001a?"))) {
         this.spr_u2030_ = this.spr_u2042_.spr_u257C_/* $VF was: spr╼ */();
         if (this.spr_u2339_.length() != 3) {
            int j = Integer.parseInt(this.spr_u2339_.substring(3));
            this.spr_u2326_ = new spriki(new sprbwk(this.spr_u2042_, j));
         } else {
            this.spr_u2326_ = new spriki(new sprbwk(this.spr_u2042_, 8 * this.spr_u2042_.spr_u257C_/* $VF was: spr╼ */()));
         }
      } else if (this.spr_u2339_.startsWith(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("#d\""))) {
         this.spr_u2030_ = this.spr_u2042_.spr_u257C_/* $VF was: spr╼ */();
         if (this.spr_u2339_.length() != 3) {
            int i = Integer.parseInt(this.spr_u2339_.substring(3));
            this.spr_u2326_ = new spriki(new spretk(this.spr_u2042_, i));
         } else {
            this.spr_u2326_ = new spriki(new spretk(this.spr_u2042_, 8 * this.spr_u2042_.spr_u257C_/* $VF was: spr╼ */()));
         }
      } else if (this.spr_u2339_.startsWith(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f:\f>\u001a?"))) {
         boolean flag;
         if (!(flag = this.spr_u2339_.equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("r'r#d\"u)v(k6"))) && this.spr_u2339_.length() != 6) {
            throw new NoSuchAlgorithmException(
               new StringBuilder().insert(0, sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u0012|\u00103\u00199]/\b,\r3\u000f(]:\u0012.]")).append(this.spr_u2339_).toString()
            );
         }

         this.spr_u2030_ = this.spr_u2042_.spr_u257C_/* $VF was: spr╼ */();
         this.spr_u2326_ = new spriki(new sprpuk(this.spr_u2042_, flag));
      } else if (this.spr_u2339_.equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("m0g.r'r#d\""))) {
         this.spr_u2030_ = 0;
         this.spr_u2326_ = new spriki(new sprxal(this.spr_u2042_));
      } else if (this.spr_u2339_.equals(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u001aL"))) {
         this.spr_u2030_ = 0;
         this.spr_u2326_ = new sprkbi(new sprqqk(this.spr_u2042_));
      } else if (this.spr_u2339_.equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("&dS\u000fQ"))) {
         this.spr_u2030_ = 0;
         this.spr_u2326_ = new sprkbi(new sprmyk(this.spr_u2042_));
      } else if (this.spr_u2339_.equals(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u0015>"))) {
         this.spr_u2030_ = this.spr_u2042_.spr_u257C_/* $VF was: spr╼ */();
         if (this.spr_u2030_ < 16) {
            throw new IllegalArgumentException(
               sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "u\u0001P\u000eK\u000eEZ\u00023k#\u000f-M\u0004G@A\u0001L@@\u0005A\u000fO\u0005\u0002\u0001\u0002\u0014U\u000fV\tO\u0005\u000f\u0010C\u0004\u0002\tD@V\bG@@\fM\u0003I\u0013K\u001aG@M\u0006\u0002\u0014J\u0005\u0002\u0003K\u0010J\u0005P@K\u0013\u0002\u0014M\u000f\u0002\u0013O\u0001N\f\f@w\u0013G@C@A\tR\bG\u0012\u0002\u0017K\u0014J@C@@\fM\u0003I@Q\tX\u0005\u0002\u000fD@C\u0014\u0002\fG\u0001Q\u0014\u0002Q\u0010X\u0002\u0002K\u0014Q@\n\u0005\f\u0007\f@c%qI"
               )
            );
         }

         this.spr_u224C_ = false;
         this.spr_u2326_ = new spriki(new sprirk(new sprswk(this.spr_u2042_)));
      } else if (this.spr_u2339_.equals(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\b/"))) {
         this.spr_u2030_ = this.spr_u2042_.spr_u257C_/* $VF was: spr╼ */();
         this.spr_u224C_ = false;
         if (this.spr_u2042_ instanceof sprekl) {
            this.spr_u2326_ = new spriki(new sprirk(new sprgxk(this.spr_u2042_)));
         } else {
            this.spr_u2326_ = new spriki(new sprirk(new sprswk(this.spr_u2042_)));
         }
      } else if (this.spr_u2339_.equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("e/d\""))) {
         this.spr_u2030_ = this.spr_u2042_.spr_u257C_/* $VF was: spr╼ */();
         this.spr_u2326_ = new spriki(new sprirk(new sprjwk(this.spr_u2042_)));
      } else if (this.spr_u2339_.equals(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b>\u001a?"))) {
         this.spr_u2030_ = this.spr_u2042_.spr_u257C_/* $VF was: spr╼ */();
         this.spr_u2326_ = new spriki(new sprirk(new sprfal(this.spr_u2042_)));
      } else if (this.spr_u2339_.equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("#v3"))) {
         this.spr_u2030_ = this.spr_u2042_.spr_u257C_/* $VF was: spr╼ */();
         this.spr_u2326_ = new spriki(new sproyk(sprhqk.spr_u253E__u2447_/* $VF was: spr┾⑇ */(this.spr_u2042_)));
      } else if (this.spr_u2339_.equals(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u001f0"))) {
         this.spr_u2030_ = 12;
         if (this.spr_u2042_ instanceof sprekl) {
            this.spr_u2326_ = new sprafi(new spravk(this.spr_u2042_));
         } else {
            this.spr_u2326_ = new sprafi(new sprjqk(this.spr_u2042_));
         }
      } else if (this.spr_u2339_.equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("/a\""))) {
         if (this.spr_u233A_ != null) {
            this.spr_u2030_ = 15;
            this.spr_u2326_ = new sprafi(new sprkuk(this.spr_u2042_, this.spr_u233A_.spr_u2500_/* $VF was: spr─ */()));
         } else {
            throw new NoSuchAlgorithmException(
               new StringBuilder().insert(0, sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e=\u0013{\t|\u000e)\r,\u0012.\t|\u00103\u00199]")).append(s).toString()
            );
         }
      } else if (this.spr_u2339_.equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("%c8"))) {
         this.spr_u2030_ = this.spr_u2042_.spr_u257C_/* $VF was: spr╼ */();
         this.spr_u2326_ = new sprafi(new sproqk(this.spr_u2042_));
      } else if (this.spr_u2339_.equals(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u001f0q.\u0015+"))) {
         this.spr_u2030_ = 12;
         this.spr_u2326_ = new sprafi(new sprltk(this.spr_u2042_));
      } else if (this.spr_u2339_.equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("'a-"))) {
         if (this.spr_u2042_ instanceof sprekl) {
            this.spr_u2030_ = this.spr_u2042_.spr_u257C_/* $VF was: spr╼ */();
            this.spr_u2326_ = new sprafi(new sprgbl(this.spr_u2042_));
         } else {
            this.spr_u2030_ = 12;
            this.spr_u2326_ = new sprafi(new sprgqk(this.spr_u2042_));
         }
      } else {
         throw new NoSuchAlgorithmException(
            new StringBuilder().insert(0, sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e=\u0013{\t|\u000e)\r,\u0012.\t|\u00103\u00199]")).append(s).toString()
         );
      }
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      SecureRandom securerandom2;
      this.spr_u232D_ = null;
      this.spr_u222C_ = null;
      super.spr_u203C_ = null;
      this.spr_u233B_ = null;
      if (!(key instanceof SecretKey)) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0005[@D\u000fP@C\fE\u000fP\tV\bO@"))
               .append(key != null ? key.getAlgorithm() : null)
               .append(
                  sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u00133\t|\u000e)\u0014(\u001c>\u00119]:\u0012.]/\u00041\u00109\t.\u0014?]9\u0013.\u0004,\t5\u00122S")
               )
               .toString()
         );
      }

      if (algorithmparameterspec == null
         && this.spr_u2042_ != null
         && this.spr_u2042_.spr_u2589_/* $VF was: spr▉ */().startsWith(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("p#\u0017M\u0014T"))) {
         throw new InvalidAlgorithmParameterException(
            sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000e>i].\u0018-\b5\u000f9\u000e|\u001c2]\u000e>i-=\u000f=\u00109\t9\u000f/.,\u0018?](\u0012|\u001f9],\u001c/\u000e9\u0019|\u00142S"
            )
         );
      }

      sprbj sprbj;
      AlgorithmParameterSpec algorithmparameterspec1;
      label338: {
         if (this.spr_u232B_ == 2 || key instanceof spruck) {
            SecretKey secretkey;
            try {
               secretkey = (SecretKey)key;
            } catch (Exception exception) {
               throw new InvalidKeyException(
                  sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("r+a3\u0013R\u0002\u0012G\u0011W\tP\u0005Q@C@q\u0005A\u0012G\u0014i\u0005[Or\"g+G\u0019")
               );
            }

            if (algorithmparameterspec instanceof PBEParameterSpec) {
               this.spr_u232D_ = (PBEParameterSpec)algorithmparameterspec;
            }

            if (secretkey instanceof PBEKey && this.spr_u232D_ == null) {
               PBEKey pbekey;
               if ((pbekey = (PBEKey)secretkey).getSalt() == null) {
                  throw new InvalidAlgorithmParameterException(
                     sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\f?\u001969\u0004|\u000f9\f)\u0014.\u0018/],\u001c.\u001c1\u0018(\u0018.\u000e|\t3]/\r9\u001e5\u001b%]/\u001c0\t"
                     )
                  );
               }

               this.spr_u232D_ = new PBEParameterSpec(pbekey.getSalt(), pbekey.getIterationCount());
            }

            if (this.spr_u232D_ == null && !(secretkey instanceof PBEKey)) {
               throw new InvalidKeyException(
                  sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\fE\u000fP\tV\bO@P\u0005S\u0015K\u0012G\u0013\u0002\u0001\u00020`%\u0002\u000bG\u0019")
               );
            }

            if (key instanceof sprgbi) {
               sprbj sprbjx;
               if ((sprbjx = ((sprgbi)key).spr_u2544__u2022_/* $VF was: spr╄• */()) instanceof sprkpk) {
                  sprbj = sprbjx;
               } else {
                  if (sprbjx != null) {
                     throw new InvalidKeyException(
                        sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "\u001d\u0011;\u0012.\u0014(\u00151].\u0018-\b5\u000f9\u000e|\u001c|-\u001e8|\u00169\u0004|\u000e)\u0014(\u001c>\u00119]:\u0012.]\f6\u001f.mO"
                        )
                     );
                  }

                  sprbj = sprjdi.spr_u233C__u233E_/* $VF was: spr⌼⌾ */(
                     secretkey.getEncoded(), 2, this.spr_u222E_, this.spr_u224B_, this.spr_u2030_ * 8, this.spr_u232D_, this.spr_u2326_.spr_u2589_/* $VF was: spr▉ */()
                  );
               }
            } else {
               sprbj = sprjdi.spr_u233C__u233E_/* $VF was: spr⌼⌾ */(
                  secretkey.getEncoded(), 2, this.spr_u222E_, this.spr_u224B_, this.spr_u2030_ * 8, this.spr_u232D_, this.spr_u2326_.spr_u2589_/* $VF was: spr▉ */()
               );
            }

            if (sprbj instanceof sprkpk) {
               this.spr_u21A0_ = (sprkpk)sprbj;
            }
         } else if (key instanceof sproak) {
            sproak sproak = (sproak)key;
            if (algorithmparameterspec instanceof PBEParameterSpec) {
               this.spr_u232D_ = (PBEParameterSpec)algorithmparameterspec;
            }

            if (sproak instanceof sprsxj && this.spr_u232D_ == null) {
               this.spr_u232D_ = new PBEParameterSpec(((sprsxj)sproak).getSalt(), ((sprsxj)sproak).getIterationCount());
            }

            if ((
               sprbj = sprjdi.spr_u233C__u233E_/* $VF was: spr⌼⌾ */(
                  sproak.getEncoded(), 0, this.spr_u222E_, this.spr_u224B_, this.spr_u2030_ * 8, this.spr_u232D_, this.spr_u2326_.spr_u2589_/* $VF was: spr▉ */()
               )
            ) instanceof sprkpk) {
               this.spr_u21A0_ = (sprkpk)sprbj;
            }
         } else if (key instanceof sprgbi) {
            sprgbi sprgbi;
            sprgbi sprgbix;
            if ((sprgbi = (sprgbi)key).spr_u203C__u201C_/* $VF was: spr‼“ */() != null) {
               this.spr_u222C_ = sprgbi.spr_u203C__u201C_/* $VF was: spr‼“ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
               sprgbix = sprgbi;
            } else {
               this.spr_u222C_ = sprgbi.getAlgorithm();
               sprgbix = sprgbi;
            }

            sprbj sprbjx;
            if (sprgbix.spr_u2544__u2022_/* $VF was: spr╄• */() != null) {
               sprbjx = sprbj = this.spr_u21C6__u233E_/* $VF was: spr⇆⌾ */(algorithmparameterspec, sprgbi.spr_u2544__u2022_/* $VF was: spr╄• */());
            } else {
               if (!(algorithmparameterspec instanceof PBEParameterSpec)) {
                  throw new InvalidAlgorithmParameterException(
                     sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "r\"g@P\u0005S\u0015K\u0012G\u0013\u00020`%\u0002\u0010C\u0012C\rG\u0014G\u0012Q@V\u000f\u0002\u0002G@Q\u0005VN"
                     )
                  );
               }

               this.spr_u232D_ = (PBEParameterSpec)algorithmparameterspec;
               sprbjx = sprbj = sprjdi.spr_u21A1__u233E_/* $VF was: spr↡⌾ */(
                  sprgbi, algorithmparameterspec, this.spr_u2326_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */()
               );
            }

            if (sprbjx instanceof sprkpk) {
               this.spr_u21A0_ = (sprkpk)sprbj;
            }
         } else if (key instanceof PBEKey) {
            PBEKey pbekey1 = (PBEKey)key;
            this.spr_u232D_ = (PBEParameterSpec)algorithmparameterspec;
            if (pbekey1 instanceof sprcwj && this.spr_u232D_ == null) {
               this.spr_u232D_ = new PBEParameterSpec(pbekey1.getSalt(), pbekey1.getIterationCount());
            }

            if ((
               sprbj = sprjdi.spr_u233C__u233E_/* $VF was: spr⌼⌾ */(
                  pbekey1.getEncoded(), this.spr_u232B_, this.spr_u222E_, this.spr_u224B_, this.spr_u2030_ * 8, this.spr_u232D_, this.spr_u2326_.spr_u2589_/* $VF was: spr▉ */()
               )
            ) instanceof sprkpk) {
               this.spr_u21A0_ = (sprkpk)sprbj;
            }
         } else {
            if (!(key instanceof sprgqh)) {
               if (this.spr_u232B_ == 0 || this.spr_u232B_ == 4 || this.spr_u232B_ == 1 || this.spr_u232B_ == 5) {
                  throw new InvalidKeyException(
                     sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u0011;\u0012.\u0014(\u00151].\u0018-\b5\u000f9\u000e|\u001c|-\u001e8|\u00169\u0004")
                  );
               }

               sprbj = new sprtpk(key.getEncoded());
               algorithmparameterspec1 = algorithmparameterspec;
               break label338;
            }

            sprbj = null;
         }

         algorithmparameterspec1 = algorithmparameterspec;
      }

      spruhi spruhi;
      if (algorithmparameterspec1 instanceof sprnji) {
         if (!this.spr_u257B__u2031_/* $VF was: spr╻‱ */(this.spr_u2339_) && !(this.spr_u2326_ instanceof sprafi)) {
            throw new InvalidAlgorithmParameterException(
               sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "!g!f0C\u0012C\rG\u0014G\u0012q\u0010G\u0003\u0002\u0003C\u000e\u0002\u000fL\f[@@\u0005\u0002\u0015Q\u0005F@U\tV\b\u0002!g!f@O\u000fF\u0005QN"
               )
            );
         }

         sprnji sprnji = (sprnji)algorithmparameterspec;
         sprtpk sprtpkx;
         spruhi spruhix;
         if (sprbj instanceof sprkpk) {
            sprtpkx = (sprtpk)((sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
            spruhix = this;
         } else {
            sprtpkx = (sprtpk)sprbj;
            spruhix = this;
         }

         sprbj = spruhix.spr_u233B_ = new sprtxk(sprtpkx, sprnji.spr_u3004__u233E_/* $VF was: spr〄⌾ */(), sprnji.spr_u2587__u2013_/* $VF was: spr▇– */(), sprnji.spr_u2523__u233E_/* $VF was: spr┣⌾ */());
         spruhi = this;
      } else {
         label292: {
            if (algorithmparameterspec instanceof IvParameterSpec) {
               if (this.spr_u2030_ != 0) {
                  IvParameterSpec ivparameterspec;
                  if ((ivparameterspec = (IvParameterSpec)algorithmparameterspec).getIV().length != this.spr_u2030_ && !(this.spr_u2326_ instanceof sprafi) && this.spr_u224C_) {
                     throw new InvalidAlgorithmParameterException(
                        new StringBuilder()
                           .insert(0, sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\n]1\b/\t|\u001f9]"))
                           .append(this.spr_u2030_)
                           .append(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u0002[\u0014G\u0013\u0002\fM\u000eEN"))
                           .toString()
                     );
                  }

                  boolean flag = sprbj instanceof sprkpk;
                  sprkpk sprkpkx;
                  spruhi spruhix;
                  if (flag) {
                     sprkpkx = new sprkpk(((sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */(), ivparameterspec.getIV());
                     sprbj = sprkpkx;
                     spruhix = this;
                  } else {
                     sprkpkx = new sprkpk(sprbj, ivparameterspec.getIV());
                     sprbj = sprkpkx;
                     spruhix = this;
                  }

                  spruhix.spr_u21A0_ = (sprkpk)sprbj;
                  spruhi = this;
                  break label292;
               }

               if (this.spr_u2339_ != null && this.spr_u2339_.equals(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u001f?"))) {
                  throw new InvalidAlgorithmParameterException(
                     sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("%a\"\u0002\rM\u0004G@F\u000fG\u0013\u0002\u000eM\u0014\u0002\u0015Q\u0005\u0002\u0001L@k6")
                  );
               }
            } else if (algorithmparameterspec instanceof sprprh) {
               sprprh sprprh = (sprprh)algorithmparameterspec;
               sprbj = new sprjlk(new sprtpk(key.getEncoded()), ((sprprh)algorithmparameterspec).spr_u251D__uFE34_/* $VF was: spr┝︴ */());
               if (sprprh.spr_u252A_/* $VF was: spr┪ */() != null && this.spr_u2030_ != 0) {
                  boolean flag1 = sprbj instanceof sprkpk;
                  sprkpk sprkpkxxx;
                  spruhi spruhix;
                  if (flag1) {
                     sprkpkxxx = new sprkpk(((sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */(), sprprh.spr_u252A_/* $VF was: spr┪ */());
                     sprbj = sprkpkxxx;
                     spruhix = this;
                  } else {
                     sprkpkxxx = new sprkpk(sprbj, sprprh.spr_u252A_/* $VF was: spr┪ */());
                     sprbj = sprkpkxxx;
                     spruhix = this;
                  }

                  spruhix.spr_u21A0_ = (sprkpk)sprbj;
               }
            } else if (algorithmparameterspec instanceof RC2ParameterSpec) {
               RC2ParameterSpec rc2parameterspec = (RC2ParameterSpec)algorithmparameterspec;
               sprbj = new sprhok(key.getEncoded(), ((RC2ParameterSpec)algorithmparameterspec).getEffectiveKeyBits());
               if (rc2parameterspec.getIV() != null && this.spr_u2030_ != 0) {
                  boolean flag2 = sprbj instanceof sprkpk;
                  sprkpk sprkpk;
                  spruhi spruhix;
                  if (flag2) {
                     sprkpk = new sprkpk(((sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */(), rc2parameterspec.getIV());
                     sprbj = sprkpk;
                     spruhix = this;
                  } else {
                     sprkpk = new sprkpk(sprbj, rc2parameterspec.getIV());
                     sprbj = sprkpk;
                     spruhix = this;
                  }

                  spruhix.spr_u21A0_ = (sprkpk)sprbj;
               }
            } else if (algorithmparameterspec instanceof RC5ParameterSpec) {
               RC5ParameterSpec rc5parameterspec = (RC5ParameterSpec)algorithmparameterspec;
               sprbj = new sprmik(key.getEncoded(), ((RC5ParameterSpec)algorithmparameterspec).getRounds());
               if (!this.spr_u2042_.spr_u2589_/* $VF was: spr▉ */().startsWith(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u001fH"))) {
                  throw new InvalidAlgorithmParameterException(
                     sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "p#\u0017@R\u0001P\u0001O\u0005V\u0005P\u0013\u0002\u0010C\u0013Q\u0005F@V\u000f\u0002\u0001\u0002\u0003K\u0010J\u0005P@V\bC\u0014\u0002\tQ@L\u000fV@p#\u0017N"
                     )
                  );
               }

               if (this.spr_u2042_.spr_u2589_/* $VF was: spr▉ */().equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("p#\u0017M\u0011R"))) {
                  if (rc5parameterspec.getWordSize() != 32) {
                     throw new InvalidAlgorithmParameterException(
                        new StringBuilder()
                           .insert(
                              0,
                              sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                                 "/\u001fH|\u001c0\u000f9\u001c8\u0004|\u000e9\t|\b,]:\u0012.]=]+\u0012.\u0019|\u000e5\u00079]3\u001b|Nn]2\u0012(]"
                              )
                           )
                           .append(rc5parameterspec.getWordSize())
                           .append(".")
                           .toString()
                     );
                  }
               } else if (this.spr_u2042_.spr_u2589_/* $VF was: spr▉ */().equals(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("p#\u0017M\u0014T"))
                  && rc5parameterspec.getWordSize() != 64) {
                  throw new InvalidAlgorithmParameterException(
                     new StringBuilder()
                        .insert(
                           0,
                           sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                              "/\u001fH|\u001c0\u000f9\u001c8\u0004|\u000e9\t|\b,]:\u0012.]=]+\u0012.\u0019|\u000e5\u00079]3\u001b|Kh]2\u0012(]"
                           )
                        )
                        .append(rc5parameterspec.getWordSize())
                        .append(".")
                        .toString()
                  );
               }

               if (rc5parameterspec.getIV() != null && this.spr_u2030_ != 0) {
                  boolean flag3 = sprbj instanceof sprkpk;
                  sprkpk sprkpkxx;
                  spruhi spruhix;
                  if (flag3) {
                     sprkpkxx = new sprkpk(((sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */(), rc5parameterspec.getIV());
                     sprbj = sprkpkxx;
                     spruhix = this;
                  } else {
                     sprkpkxx = new sprkpk(sprbj, rc5parameterspec.getIV());
                     sprbj = sprkpkxx;
                     spruhix = this;
                  }

                  spruhix.spr_u21A0_ = (sprkpk)sprbj;
               }
            } else {
               if (algorithmparameterspec instanceof spribi) {
                  spribi spribi = (spribi)algorithmparameterspec;
                  sprbj = new spraxk((sprtpk)sprbj, spribi.spr_u2556__u233E_/* $VF was: spr╖⌾ */(), spribi.spr_u252C__uFE34_/* $VF was: spr┬︴ */(), spribi.spr_u258E__u233E_/* $VF was: spr▎⌾ */());
                  spruhi = this;
                  break label292;
               }

               if (spruji.spr_u25A4__u233E_/* $VF was: spr▤⌾ */(algorithmparameterspec)) {
                  if (!this.spr_u257B__u2031_/* $VF was: spr╻‱ */(this.spr_u2339_) && !(this.spr_u2326_ instanceof sprafi)) {
                     throw new InvalidAlgorithmParameterException(
                        sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "\u001b>\u0011-=\u000f=\u00109\t9\u000f\u000f\r9\u001e|\u001e=\u0013|\u00122\u0011%]>\u0018|\b/\u00188]+\u0014(\u0015|<\u0019<\u0018]1\u00128\u0018/S"
                        )
                     );
                  }

                  sprtpk sprtpk;
                  spruhi spruhix;
                  if (sprbj instanceof sprkpk) {
                     sprtpk = (sprtpk)((sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
                     spruhix = this;
                  } else {
                     sprtpk = (sprtpk)sprbj;
                     spruhix = this;
                  }

                  sprbj = spruhix.spr_u233B_ = spruji.spr_u2102__u233E_/* $VF was: sprℂ⌾ */(sprtpk, algorithmparameterspec);
                  spruhi = this;
                  break label292;
               }

               if (algorithmparameterspec != null && !(algorithmparameterspec instanceof PBEParameterSpec)) {
                  throw new InvalidAlgorithmParameterException(
                     sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015L\u000bL\u000fU\u000e\u0002\u0010C\u0012C\rG\u0014G\u0012\u0002\u0014[\u0010GN")
                  );
               }
            }

            spruhi = this;
         }
      }

      label278: {
         if (spruhi.spr_u2030_ != 0 && !(sprbj instanceof sprkpk) && !(sprbj instanceof sprtxk)) {
            SecureRandom securerandom1 = securerandom;
            if (securerandom == null) {
               securerandom1 = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
            }

            if (i == 1 || i == 3) {
               byte[] abyte1 = new byte[this.spr_u2030_];
               boolean flag4 = true;
               byte[] abyte = abyte1;
               securerandom1.nextBytes(abyte);
               this.spr_u21A0_ = (sprkpk)(sprbj = new sprkpk(sprbj, abyte));
               securerandom2 = securerandom;
               break label278;
            }

            if (this.spr_u2326_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */().indexOf(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f:\f>\u001a?")) < 0) {
               throw new InvalidAlgorithmParameterException(
                  sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eM@k6\u0002\u0013G\u0014\u0002\u0017J\u0005L@M\u000eG@G\u0018R\u0005A\u0014G\u0004")
               );
            }
         }

         securerandom2 = securerandom;
      }

      if (securerandom2 != null && this.spr_u232C_) {
         sprbj = new sprbgk(sprbj, securerandom);
      }

      try {
         spruhi spruhix;
         switch (i) {
            case 1:
            case 3:
               spruhix = this;


               this.spr_u2326_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
               break;
            case 2:
            case 4:
               spruhix = this;
               this.spr_u2326_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprbj);
               break;
            default:
               throw new InvalidParameterException(
                  new StringBuilder()
                     .insert(0, sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b2\u00162\u0012+\u0013|\u0012,\u00103\u00199]"))
                     .append(i)
                     .append(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("@R\u0001Q\u0013G\u0004"))
                     .toString()
               );
         }

         if (spruhix.spr_u2326_ instanceof sprafi && this.spr_u233B_ == null) {
            spriw spriw = sprafi.spr_u2543__u233C_/* $VF was: spr╃⌼ */((sprafi)this.spr_u2326_);
            this.spr_u233B_ = new sprtxk((sprtpk)this.spr_u21A0_.spr_u25D1_/* $VF was: spr◑ */(), spriw.spr_u2444_/* $VF was: spr⑄ */().length * 8, this.spr_u21A0_.spr_u252A_/* $VF was: spr┪ */());
         }
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new InvalidAlgorithmParameterException(illegalargumentexception.getMessage(), illegalargumentexception);
      } catch (Exception exception1) {
         throw new sprshi(exception1.getMessage(), exception1);
      }
   }

   public spruhi(sprzu sprzu) {
      this.spr_u224C_ = true;
      this.spr_u232D_ = null;
      this.spr_u222C_ = null;
      this.spr_u2339_ = null;
      this.spr_u2042_ = sprzu.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */();
      spruhi spruhi;
      if (sprzu.spr_u2589_/* $VF was: spr▉ */().indexOf(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u001f0")) >= 0) {
         spruhi = this;
         this.spr_u2030_ = 12;
      } else {
         spruhi = this;
         this.spr_u2030_ = this.spr_u2042_.spr_u257C_/* $VF was: spr╼ */();
      }

      spruhi.spr_u2326_ = new sprafi(sprzu);
   }

   @Override
   public int engineGetBlockSize() {
      return this.spr_u2042_ == null ? -1 : this.spr_u2042_.spr_u257C_/* $VF was: spr╼ */();
   }

   public spruhi(sprmr sprmr, boolean i, int j) {
      this.spr_u224C_ = true;
      this.spr_u232D_ = null;
      this.spr_u222C_ = null;
      this.spr_u2339_ = null;
      this.spr_u2042_ = sprmr;
      this.spr_u224C_ = (boolean)i;
      this.spr_u2326_ = new spriki(sprmr);
      this.spr_u2030_ = j / 8;
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidKeyException(invalidalgorithmparameterexception.getMessage());
      }
   }

   @Override
   public void engineUpdateAAD(ByteBuffer bytebuffer) {
      int i;
      if ((i = bytebuffer.remaining()) >= 1) {
         if (bytebuffer.hasArray()) {
            this.engineUpdateAAD(bytebuffer.array(), bytebuffer.arrayOffset() + bytebuffer.position(), i);
            ((Buffer)bytebuffer).position(bytebuffer.limit());
         } else if (i <= 512) {
            byte[] abyte2 = new byte[i];
            boolean flag = true;
            byte[] abyte1 = abyte2;
            bytebuffer.get(abyte1);
            this.engineUpdateAAD(abyte1, 0, abyte1.length);
            sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte1, (byte)0);
         } else {
            byte[] abyte3 = new byte[512];
            boolean flag1 = true;
            byte[] abyte = abyte3;

            do {
               int j = Math.min(abyte.length, i);
               bytebuffer.get(abyte, 0, j);
               this.engineUpdateAAD(abyte, 0, j);
               i -= j;
            } while (i > 0);

            sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte, (byte)0);
         }
      }
   }

   @Override
   public int engineGetKeySize(Key key) {
      return key.getEncoded().length * 8;
   }

   public spruhi(sprirk sprirk, int i) {
      this(sprirk, true, i);
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      int k = 0;
      byte[] abyte3 = new byte[this.engineGetOutputSize(j)];
      boolean flag = true;
      byte[] abyte1 = abyte3;
      if (j != 0) {
         k = this.spr_u2326_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, 0);
      }

      try {
         k += this.spr_u2326_.spr_u257E_/* $VF was: spr╾ */(abyte1, k);
      } catch (sprddl sprddl) {
         throw new IllegalBlockSizeException(sprddl.getMessage());
      }

      if (k == abyte1.length) {
         return abyte1;
      }

      if (k > abyte1.length) {
         throw new IllegalBlockSizeException(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0013(\u0018.\u0013=\u0011|\u001f)\u001b:\u0018.]3\u000b9\u000f:\u00113\n"));
      }

      abyte3 = new byte[k];
      flag = true;
      byte[] abyte2 = abyte3;
      System.arraycopy(abyte1, 0, abyte2, 0, k);
      return abyte2;
   }

   public spruhi(sprirk sprirk, boolean i, int j) {
      this.spr_u224C_ = true;
      this.spr_u232D_ = null;
      this.spr_u222C_ = null;
      this.spr_u2339_ = null;
      this.spr_u2042_ = sprirk.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */();
      this.spr_u2326_ = new spriki(sprirk);
      this.spr_u224C_ = (boolean)i;
      this.spr_u2030_ = j / 8;
   }

   public spruhi(sprmr sprmr, int i) {
      this(sprmr, true, i);
   }

   @Override
   public int engineGetOutputSize(int i) {
      return this.spr_u2326_.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i);
   }

   public spruhi(spriw spriw, boolean i, int j) {
      this.spr_u224C_ = true;
      this.spr_u232D_ = null;
      this.spr_u222C_ = null;
      this.spr_u2339_ = null;
      this.spr_u2042_ = null;
      this.spr_u224C_ = (boolean)i;
      this.spr_u2030_ = j;
      this.spr_u2326_ = new sprafi(spriw);
   }

   public spruhi(sprzu sprzu, boolean i, int j) {
      this.spr_u224C_ = true;
      this.spr_u232D_ = null;
      this.spr_u222C_ = null;
      this.spr_u2339_ = null;
      this.spr_u2042_ = sprzu.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */();
      this.spr_u224C_ = (boolean)i;
      this.spr_u2030_ = j;
      this.spr_u2326_ = new sprafi(sprzu);
   }

   public spruhi(sprmr sprmr, int i, int j, int k, int l) {
      this.spr_u224C_ = true;
      this.spr_u232D_ = null;
      this.spr_u222C_ = null;
      this.spr_u2339_ = null;
      this.spr_u2042_ = sprmr;
      this.spr_u232B_ = i;
      this.spr_u222E_ = j;
      this.spr_u224B_ = k;
      this.spr_u2030_ = l;
      this.spr_u2326_ = new spriki(sprmr);
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      if (algorithmparameters != null && (algorithmparameterspec = sprmfi.spr_u258B__u233C_/* $VF was: spr▋⌼ */(algorithmparameters, spr_u2327_)) == null) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003C\u000e\u0005\u0014\u0002\bC\u000eF\fG@R\u0001P\u0001O\u0005V\u0005P@"))
               .append(algorithmparameters.toString())
               .toString()
         );
      }

      this.engineInit(i, key, algorithmparameterspec, securerandom);
      super.spr_u203C_ = algorithmparameters;
   }

   private boolean spr_u257B__u2031_(String arg0) {
      return sprdoha.spr_u2156__u201C_("#a-").equals(arg0) || sprhky.spr_u2156__u201C_("8\u001d%").equals(arg0) || sprdoha.spr_u2156__u201C_("'a-").equals(arg0) || sprhky.spr_u2156__u201C_(":\u001f0q.\u0015+").equals(arg0) || sprdoha.spr_u2156__u201C_("/a\"").equals(arg0);
   }
}
