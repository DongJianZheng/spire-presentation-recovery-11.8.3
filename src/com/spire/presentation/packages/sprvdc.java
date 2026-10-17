package com.spire.presentation.packages;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;

public class sprvdc extends sprysb {
   private spryve spr_u2031_;

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         throw new IOException(sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"L<L8U9\u00021M%O6VwQ'G4K1K2F"));
      }

      this.spr_u2031_ = spryve.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
   }

   @Override
   public byte[] engineGetEncoded(String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         throw new IOException(sprvao.spr_u2156__u201C_/* $VF was: spr⅖“ */("*F4F0_1\b9G-E>\\\u007f[/M<A9A:L"));
      } else {
         return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
      }
   }

   @Override
   public String engineToString() {
      return sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0014o");
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (sprnwb.spr_u2584__u2022_/* $VF was: spr▄• */() != null) {
         try {
            Class oclass1 = sprnwb.spr_u2584__u2022_/* $VF was: spr▄• */();
            Class[] aclass = new Class[2];
            boolean flag = true;
            aclass[0] = int.class;
            aclass[1] = byte[].class;
            Constructor constructor = oclass1.getConstructor(aclass);
            Object[] aobject = new Object[2];
            flag = true;
            aobject[0] = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(this.spr_u2031_.spr_u2159__u222B_/* $VF was: spr⅙∫ */());
            aobject[1] = this.spr_u2031_.spr_u2587__u2013_/* $VF was: spr▇– */();
            return (AlgorithmParameterSpec)constructor.newInstance(aobject);
         } catch (NoSuchMethodException nosuchmethodexception) {
            throw new InvalidParameterSpecException(sprvao.spr_u2156__u201C_/* $VF was: spr⅖“ */("F0\b<G1[+Z*K+G-\b9G*F;\t"));
         } catch (Exception exception) {
            throw new InvalidParameterSpecException(
               new StringBuilder().insert(0, sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("A8L$V%W4V>M9\u00021C>N2Fm\u0002")).append(exception.getMessage()).toString()
            );
         }
      } else {
         throw new InvalidParameterSpecException(
            new StringBuilder().insert(0, sprvao.spr_u2156__u201C_/* $VF was: spr⅖“ */("*F4F0_1\b/I-I2M+M-\b,X:Ke\b")).append(oclass.getName()).toString()
         );
      }
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      this.spr_u2031_ = spryve.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (sprnwb.spr_u2584__u2022_/* $VF was: spr▄• */() != null) {
         try {
            Class oclass = sprnwb.spr_u2584__u2022_/* $VF was: spr▄• */();
            String s = sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("E2V\u0003n2L");
            Class[] aclass = new Class[0];
            boolean flag = true;
            Method method = oclass.getDeclaredMethod(s, aclass);
            oclass = sprnwb.spr_u2584__u2022_/* $VF was: spr▄• */();
            s = sprvao.spr_u2156__u201C_/* $VF was: spr⅖“ */("O:\\\u0016~");
            aclass = new Class[0];
            flag = true;
            Method method1 = oclass.getDeclaredMethod(s, aclass);
            Object[] aobject = new Object[0];
            boolean flag1 = true;
            byte[] abyte = (byte[])method1.invoke(algorithmparameterspec, aobject);
            Object[] aobject1 = new Object[0];
            boolean flag2 = true;
            this.spr_u2031_ = new spryve(abyte, (Integer)method.invoke(algorithmparameterspec, aobject1));
         } catch (Exception exception) {
            throw new InvalidParameterSpecException(sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014C9L8VwR%M4G$Qwe\u0014o\u0007C%C:G#G%q'G4\f"));
         }
      }
   }

   @Override
   public byte[] engineGetEncoded() throws IOException {
      return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
   }
}
