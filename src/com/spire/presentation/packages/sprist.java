package com.spire.presentation.packages;

public class sprist extends sprvzs {
   public static final float spr_u2122_ = Float.NaN;
   private sprfer spr_u2021_;
   public static final sprker spr_u2022_ = sprker.spr_u201D_;
   private sprfqt spr_u00AE_;
   private sprybt spr_u00A9_;
   private String spr_u2019_;
   private String spr_u00B6_;
   private sprent spr_u201C_;
   private String spr_u2018_;
   public static final sprfer spr_u2020_ = sprfer.spr_u2031_;
   private sprker spr_u2026_;
   private sprwct spr_u203C_;
   private static final sprusca spr_u201D_;
   private float spr_u2031_;

   public void spr_u2018__u2551_/* $VF was: spr‘║ */(sprfer sprfer) {
      this.spr_u2021_ = sprfer;
   }

   public sprfqt spr_u251E__u2551_/* $VF was: spr┞║ */() {
      return this.spr_u00AE_;
   }

   static {
      String[] astring = new String[8];
      boolean flag = true;
      astring[0] = "cBhvr";
      astring[1] = "tavLst";
      astring[2] = "by";
      astring[3] = "from";
      astring[4] = "to";
      astring[5] = "calcmode";
      astring[6] = "valueType";
      astring[7] = "p14:bounceEnd";
      spr_u201D_ = new sprusca(astring);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u00B6_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("by", this.spr_u00B6_);
      }

      if (this.spr_u2019_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("from", this.spr_u2019_);
      }

      if (this.spr_u2018_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("to", this.spr_u2018_);
      }

      if (this.spr_u2026_ != spr_u2022_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("calcmode", sprcvs.spr_u2518__u2555_/* $VF was: spr┘╕ */(this.spr_u2026_));
      }

      if (this.spr_u2021_ != spr_u2020_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("valueType", sprozs.spr_u2513__u2554_/* $VF was: spr┓╔ */(this.spr_u2021_));
      }

      if (!sprpaia.spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(this.spr_u2031_)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "p14:bounceEnd",
            spruwga.spr_u2527__u06E9__uFEFF__u2014_/* $VF was: spr┧۩﻿— */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2031_ * 1000.0F), 14))
         );
      }

      this.spr_u00A9_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "cBhvr");
      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "tavLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u2538__u2553_/* $VF was: spr┸╓ */(String s) {
      this.spr_u2019_ = s;
   }

   public void spr_u2580__u2554_/* $VF was: spr▀╔ */(String s) {
      this.spr_u00B6_ = s;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u00A9_ = new sprybt();
   }

   public float spr_u2022__u2553_/* $VF was: spr•╓ */() {
      return this.spr_u2031_;
   }

   public sprfer spr_u2594__u21AE_/* $VF was: spr▔↮ */() {
      return this.spr_u2021_;
   }

   public sprent spr_u00AC__u2550_/* $VF was: spr¬═ */() {
      return this.spr_u201C_;
   }

   public String spr_u215E__u2557_/* $VF was: spr⅞╗ */() {
      return this.spr_u00B6_;
   }

   public sprwct spr_u2509__u2551_/* $VF was: spr┉║ */() {
      return this.spr_u203C_;
   }

   public sprker spr_u2013__u2550_/* $VF was: spr–═ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201C_ = new sprcqt(this);
      this.spr_u00AE_ = new sprfqt() {
         @Override
         public void spr_u21A0__u2555_/* $VF was: spr↠╕ */(sprwct sprwct) {
            sprist.this.spr_u25A6__u2551_/* $VF was: spr▦║ */(sprwct);
         }
      };
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = spr_u2022_;
      this.spr_u2021_ = spr_u2020_;
      this.spr_u2031_ = Float.NaN;
   }

   public void spr_u251F__u2554_/* $VF was: spr┟╔ */(float f) {
      this.spr_u2031_ = f;
   }

   public sprist() {
   }

   public sprist(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public String spr_u2535__u2556_/* $VF was: spr┵╖ */() {
      return this.spr_u2019_;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label69:
         while (true) {
            int j = i;

            label67:
            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label69;
               }

               sprist sprist;
               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprist = this;
                        break;
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u203C_ = new sprwct(sprlnga);
                     } catch (Exception exception2) {
                        j = i;
                        exception2.printStackTrace();
                        continue;
                     }

                     j = i;
                     continue;
                  default:
                     byte b0;
                     j = b0 = 1;
                     continue;
               }

               while (true) {
                  try {
                     if (true) {
                        sprist.spr_u00A9_ = new sprybt(sprlnga);
                        break;
                     }
                  } catch (Exception exception1) {
                     j = i;
                     exception1.printStackTrace();
                     continue label67;
                  }
               }

               j = i;
            }

            return;
         }
      }
   }

   public sprybt spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */() {
      return this.spr_u00A9_;
   }

   public void spr_uFE34__u2553_/* $VF was: spr︴╓ */(sprker sprker) {
      this.spr_u2026_ = sprker;
   }

   public void spr_u2539__u2554_/* $VF was: spr┹╔ */(String s) {
      this.spr_u2018_ = s;
   }

   public String spr_u3004__u2556_/* $VF was: spr〄╖ */() {
      return this.spr_u2018_;
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block9: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u201D_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 2: {
                           this.spr_u00B6_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 3: {
                           this.spr_u2019_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 4: {
                           this.spr_u2018_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 5: {
                           this.spr_u2026_ = sprcvs.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 6: {
                           this.spr_u2021_ = sprozs.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 7: {
                           this.spr_u2031_ = reader.spr_u2540_().charAt(reader.spr_u2540_().length() - 1) == '%' ? spresca.spr_u25A9__u2157_((Object)spruwga.spr_u2120__u2530_((String)sprraia.spr_u2247__u222B__uFEFF__u2014_((String)reader.spr_u2540_(), (int)0, (int)(reader.spr_u2540_().length() - 1))), (int)14) : (float)spruwga.spr_u244A__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 1000.0f;
                           sprlnga2 = reader;
                           continue block9;
                       }
                   }
                   break;
               }
           }
       }

   private void spr_u25A6__u2551_(sprwct value) {
      this.spr_u203C_ = value;
   }

   public static void spr_u2526__u2551_(com.spire.presentation.packages.sprist arg0, com.spire.presentation.packages.sprwct arg1) {
      arg0.spr_u25A6__u2551_((com.spire.presentation.packages.sprwct)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprwct spr_u251A__u2551_(com.spire.presentation.packages.sprist arg0) {
      com.spire.presentation.packages.sprwct recoveredValue0 = arg0.spr_u250A__u2553_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprwct spr_u250A__u2553_() {
      com.spire.presentation.packages.sprwct recoveredValue0 = ((com.spire.presentation.packages.sprist)(this)).spr_u203C_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(("3\u0013\u0010\u0004\\\u0012\u0012\u0018\\A\b\u001c\n1\u000f\tB]\u0019\u0011\u0019\u0010\u0019\u0013\b]\u001f\u001c\u0012]\u001e\u0018\\\u001c\u0018\u0019\u0019\u0019R"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprwct recoveredValue6 = new com.spire.presentation.packages.sprwct();
      ((com.spire.presentation.packages.sprist)(this)).spr_u203C_ = recoveredValue6;
      com.spire.presentation.packages.sprwct recoveredValue7 = ((com.spire.presentation.packages.sprist)(this)).spr_u203C_;
      return (com.spire.presentation.packages.sprwct)(recoveredValue7);
   }
}
