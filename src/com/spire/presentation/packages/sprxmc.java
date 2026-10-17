package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;

public class sprxmc extends AlgorithmParametersSpi {
   public sprpmb spr_u2031_;

   @Override
   public byte[] engineGetEncoded() {
      try {
         sprlre sprlrex;
         sprlre sprlrex__local15_17 = sprlrex = new sprlre();
         sprlrex__local15_17.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u2031_.spr_u2527__u2030_/* $VF was: spr┧‰ */()));
         sprlrex__local15_17.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u2031_.spr_u2529__u2030_/* $VF was: spr┩‰ */()));
         sprlrex__local15_17.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u2031_.spr_u2506__u2031_/* $VF was: spr┆‱ */()));
         return new sprpse(sprlrex__local15_17).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("|:K'Kh\\&Z']!W/\u0019\u0001|\u001bi)K)T-M-K;"));
      }
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprniy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"cO}C"))) {
         throw new IOException(
            new StringBuilder().insert(0, sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dW#W'N&\u00198X:X%\\<\\:\u0019.V:T)Mh")).append(s).toString()
         );
      }

      this.engineInit(abyte);
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof sprpmb)) {
         throw new InvalidParameterSpecException(
            sprniy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "3\b)\u001d\u001b?\u001b \u001f9\u001f?)=\u001f.Z?\u001f<\u000f$\b(\u001em\u000e\"Z$\u0014$\u000e$\u001b!\u0013>\u001fm\u001bm3\b)m\u001b!\u001d\"\b$\u000e%\u0017m\n,\b,\u0017(\u000e(\b>Z\"\u0018'\u001f.\u000e"
            )
         );
      }

      this.spr_u2031_ = (sprpmb)algorithmparameterspec;
   }

   @Override
   public AlgorithmParameterSpec engineGetParameterSpec(Class oclass) throws InvalidParameterSpecException {
      if (oclass == null) {
         throw new NullPointerException(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */(")K/L%\\&MhM'\u0019/\\<i)K)T-M-K\u001bI-ZhT=J<\u0019&V<\u0019*\\hW=U$"));
      } else {
         return this.spr_u2556__u2022_/* $VF was: spr╖• */(oclass);
      }
   }

   public boolean spr_u2520__u2031_/* $VF was: spr┠‱ */(String s) {
      return s == null || s.equals("ASN.1");
   }

   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass == sprpmb.class) {
         return this.spr_u2031_;
      } else {
         throw new InvalidParameterSpecException(
            sprniy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000f#\u0011#\u0015:\u0014m\n,\b,\u0017(\u000e(\bm\t=\u001f.Z=\u001b>\t(\u001em\u000e\"Z\b\u0016\n\u001b \u001b!Z=\u001b?\u001b \u001f9\u001f?\tm\u0015/\u0010(\u00199T"
            )
         );
      }
   }

   @Override
   public byte[] engineGetEncoded(String s) {
      return !this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u0017}\tq")) ? null : this.engineGetEncoded();
   }

   @Override
   public String engineToString() {
      return sprniy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004?\u001eZ\u001d\u001b?\u001b \u001f9\u001f?\t");
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      try {
         sprbne sprbne = (sprbne)sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte);
         this.spr_u2031_ = new sprpmb(
            ((sprxue)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */(),
            ((sprxue)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */(),
            ((sprooe)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0)).spr_u2540_/* $VF was: spr╀ */().intValue()
         );
      } catch (ClassCastException classcastexception) {
         throw new IOException(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006V<\u0019)\u0019>X$P,\u0019\u0001|\u001b\u0019\u0018X:X%\\<\\:\u0019-W+V,P&^f"));
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new IOException(sprniy.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\"\u000em\u001bm\f,\u0016$\u001em3\b)m*,\b,\u0017(\u000e(\bm\u001f#\u0019\"\u001e$\u0014*T"));
      }
   }
}
