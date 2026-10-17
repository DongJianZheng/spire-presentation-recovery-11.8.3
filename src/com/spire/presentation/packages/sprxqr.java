package com.spire.presentation.packages;

import com.spire.presentation.Shape;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class sprxqr {
   private float spr_u2020_;
   private float spr_u2026_;
   private sproxq spr_u203C_;
   private List<Shape> spr_u201D_ = new ArrayList<>();
   private BufferedImage spr_u2031_;

   public void spr_u2513__u2541_/* $VF was: spr┓╁ */(float f) {
      this.spr_u2020_ = f;
   }

   public void spr_u253F__u2541_/* $VF was: spr┿╁ */(sprdtz sprdtz, spraeca spraeca) {
      List list = this.spr_u00AC__u00AE_/* $VF was: spr¬® */();

      int a;
      for (int j = a = 0; j < list.size(); j = ++a) {
         Shape shape = (Shape)list.get(a);

         try {
            shape.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
         } catch (Exception exception) {
            if (!(shape instanceof sprzwba) || !(exception instanceof spreeja)) {
               exception.printStackTrace();
            }
         }
      }
   }

   public BufferedImage spr_u2523__u00A7_/* $VF was: spr┣§ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4;
      int l1 = 5 << 4 ^ 4 << 1;
      int i2 = (3 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public float spr_u2541__u251B_/* $VF was: spr╁┛ */() {
      return this.spr_u2026_;
   }

   public sproxq spr_u2525__u2541_/* $VF was: spr┥╁ */() {
      return this.spr_u203C_;
   }

   public void spr_u253B__u2541_/* $VF was: spr┻╁ */(sproxq sproxq) {
      this.spr_u203C_ = sproxq;
   }

   public List<Shape> spr_u00AC__u00AE_/* $VF was: spr¬® */() {
      return this.spr_u201D_;
   }

   public void spr_u233B__u2540_/* $VF was: spr⌻╀ */(BufferedImage bufferedimage) {
      this.spr_u2031_ = bufferedimage;
   }

   public float spr_u257E__u251B_/* $VF was: spr╾┛ */() {
      return this.spr_u2020_;
   }

   public sprxqr(sproxq sproxq) {
      this.spr_u203C_ = sproxq;
   }

   public void spr_uFE34__u2541_/* $VF was: spr︴╁ */(float f) {
      this.spr_u2026_ = f;
   }

   public void spr_u2505__u2541_/* $VF was: spr┅╁ */(Shape shape) {
      this.spr_u201D_.add(shape);
   }
}
