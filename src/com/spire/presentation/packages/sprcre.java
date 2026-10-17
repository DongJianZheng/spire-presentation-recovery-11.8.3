package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprcre extends sprvva {
   public static sprcre spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprcre) {
         return (sprcre)object;
      }

      if (object != null) {
         try {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object));
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("#U,X Pe@*\u0014&[+G1F0W1\u0014\u000ba\txeR7[(\u0014'M1Q\u001ei\u007f\u0014"))
                  .append(ioexception.getMessage())
                  .toString()
            );
         } catch (ClassCastException classcastexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprprc.spr_u2156__u201C_/* $VF was: spr⅖“ */("`j~jzs{$zf\u007favp5m{$raaM{wae{gp,<>5"))
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return null;
      }
   }

   @Override
   public String toString() {
      return sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ba\tx");
   }

   @Override
   public int hashCode() {
      return -1;
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      return sprvva instanceof sprcre;
   }

   @Override
   public abstract void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException;
}
