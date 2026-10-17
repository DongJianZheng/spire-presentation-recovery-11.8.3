package com.spire.presentation.converter.video;

import com.spire.presentation.packages.sprlkr;
import com.spire.presentation.packages.sprwob;
import java.io.File;

public class SaveToVideoOption {
   private SaveToVideoOption(Builder builder) {
      this.spr_u2031_ = Builder.spr_u253C__u2541_(builder);
      this.spr_u201D_ = Builder.spr_u258D__u2540_(builder);
      this.spr_u2026_ = Builder.spr_u21C6__u2541_(builder);
      this.spr_u203C_ = Builder.spr_u2535__u2541_(builder);
   }
   public SaveToVideoOption(Builder builder, com.spire.presentation.packages.sprzkr marker) {
      this(builder);
   }

   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private String spr_u2031_;

   public int spr_u251B__u2540_/* $VF was: spr┛╀ */() {
      return this.spr_u2026_;
   }

   public String spr_u250A__u2541_/* $VF was: spr┊╁ */() {
      return this.spr_u2031_;
   }

   public int spr_u2543__u2541_/* $VF was: spr╃╁ */() {
      return this.spr_u201D_;
   }

   public int spr_u2550__u2540_/* $VF was: spr═╀ */() {
      return this.spr_u203C_;
   }

   public void spr_u25A5__u2540_/* $VF was: spr▥╀ */(int i) {
      this.spr_u2026_ = i;
   }

   public static class Builder {
      public static int spr_u2535__u2541_(Builder builder) { return builder.spr_u2031_; }
      public static String spr_u253C__u2541_(Builder builder) { return builder.spr_u203C_; }
      public static int spr_u258D__u2540_(Builder builder) { return builder.spr_u201D_; }
      public static int spr_u21C6__u2541_(Builder builder) { return builder.spr_u2026_; }

      private int spr_u2026_ = 30;
      private String spr_u203C_;
      private int spr_u201D_ = 8;
      private int spr_u2031_ = 5;

      public SaveToVideoOption.Builder setThreadsCount(int i) {
         this.spr_u201D_ = i > 0 ? i : 1;
         return this;
      }

      public SaveToVideoOption.Builder setDurationForEachSlide(int i) {
         this.spr_u2031_ = i > 0 ? Math.min(i, 300) : 0;
         return this;
      }

      public SaveToVideoOption build() {
         return new SaveToVideoOption(this, null);
      }

      public SaveToVideoOption.Builder setFps(int i) {
         i = i > 0 ? Math.min(i, 60) : 1;
         this.spr_u2026_ = i;
         return this;
      }

      public Builder(String s) {
         String s1 = System.getProperty(sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("&_,SnE%F!D!B/D"));
         if ((s == null || s.trim().equals("")) && (s = sprlkr.spr_u2539__u2541_/* $VF was: spr┹╁ */()) == null) {
            throw new IllegalStateException(sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("#W.\u00114\u0016&_.R`P&[0S'\u0016)X`E9E4S-\u00160W4^"));
         }

         File a;
         if ((a = new File(s)).isFile()) {
            s = a.getParent();
         }

         if (!s.endsWith(s1)) {
            s = new StringBuilder().insert(0, s).append(s1).toString();
         }

         this.spr_u203C_ = s;
         int ax;
         if ((ax = sprlkr.spr_u215A__u2540_/* $VF was: spr⅚╀ */(s)) != 0) {
            throw new IllegalStateException(
               new StringBuilder().insert(0, sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("s2D/D`P&[0S'\u0016%N)B\u0003Y$Sz\u0016")).append(ax).toString()
            );
         }
      }
   }
}
