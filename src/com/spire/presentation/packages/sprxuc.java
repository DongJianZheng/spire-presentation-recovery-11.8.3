package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;

public class sprxuc extends sprgtc {
   public sprmgd spr_u2022_;
   public short[] spr_u00AE_;
   public sprmtc spr_u00A9_;
   public sprfc spr_u2019_;
   public byte[] spr_u00B6_ = null;
   public short[] spr_u201C_;
   public byte[] spr_u2018_;
   public sprxf spr_u2020_;
   public sprrkd spr_u2026_ = null;
   public sprhgb spr_u203C_;
   public sprzmd spr_u201D_;
   public int[] spr_u2031_;

   @Override
   public byte[] spr_u25A0_/* $VF was: spr■ */() throws IOException {
      byte[] abyte;
      byte[] abyte1 = this.spr_u203C__uFE34_/* $VF was: spr‼︴ */((abyte = this.spr_u2019_.spr_u25D1__uFEFF__u2014_/* $VF was: spr◑﻿— */()).length);
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream(4 + abyte1.length + abyte.length);
      sprzsc.spr_u2440__u2023_/* $VF was: spr⑀‣ */(abyte1, bytearrayoutputstream);
      sprzsc.spr_u2440__u2023_/* $VF was: spr⑀‣ */(abyte, bytearrayoutputstream);
      return bytearrayoutputstream.toByteArray();
   }

   public sprxuc(int i, Vector vector, sprfc sprfc, sprzmd sprzmd, int[] aint, short[] ashort, short[] ashort1) {
      super(i, vector);
      this.spr_u2022_ = null;
      this.spr_u203C_ = null;
      this.spr_u00A9_ = null;
      this.spr_u2020_ = null;
      switch (i) {
         case 13:
         case 14:
         case 15:
         case 24:
            this.spr_u2019_ = sprfc;
            this.spr_u201D_ = sprzmd;
            this.spr_u2031_ = aint;
            this.spr_u00AE_ = ashort;
            this.spr_u201C_ = ashort1;
            return;
         default:
            throw new IllegalArgumentException(sprcwr.spr_u2156__u201C_/* $VF was: spr⅖“ */("yR\u007fI|LcNxYh\u001cgYu\u001ciDoTmRkY,]`[cNeHdQ"));
      }
   }

   @Override
   public void spr_u2591_(com.spire.presentation.packages.sprbbd arg0) throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
      if (!(recoveredValue0 == 15)) {
         com.spire.presentation.packages.spryad recoveredValue2 = new com.spire.presentation.packages.spryad((short)((short)(10)));
         throw recoveredValue2;
      }
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprbbd)(arg0)).spr_u250A__u2013_();
      if (!((recoveredValue3 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.spryad recoveredValue5 = new com.spire.presentation.packages.spryad((short)((short)(42)));
         throw recoveredValue5;
      }
      com.spire.presentation.packages.sprcge recoveredValue6 = ((com.spire.presentation.packages.sprbbd)(arg0)).spr_u250A__uFE3B_((int)(0));
      com.spire.presentation.packages.sprcge recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprdce recoveredValue8 = ((com.spire.presentation.packages.sprcge)(recoveredValue6)).spr_u2503__u203B_();
      com.spire.presentation.packages.sprdce recoveredValue9 = recoveredValue8;
      tryExitrecoveredValue10: {
try {
         com.spire.presentation.packages.sprhgb recoveredValue11 = com.spire.presentation.packages.sprhcd.spr_u322B__u20E1__u2023_((com.spire.presentation.packages.sprdce)(recoveredValue9));
         ((com.spire.presentation.packages.sprxuc)(this)).spr_u203C_ = recoveredValue11;
         
         break tryExitrecoveredValue10;
      } catch (java.lang.RuntimeException recoveredValue13) {
         com.spire.presentation.packages.spryad recoveredValue15 = new com.spire.presentation.packages.spryad((short)((short)(43)));
         throw recoveredValue15;
      }
      }
      com.spire.presentation.packages.sprhgb recoveredValue16 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u203C_;
      boolean recoveredValue17 = ((com.spire.presentation.packages.sprhgb)(recoveredValue16)).spr_uFEFF__u2014__u2046_();
      if (!((recoveredValue17 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.spryad recoveredValue19 = new com.spire.presentation.packages.spryad((short)((short)(80)));
         throw recoveredValue19;
      }
      com.spire.presentation.packages.sprhgb recoveredValue20 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u203C_;
      com.spire.presentation.packages.sprmtc recoveredValue21 = (com.spire.presentation.packages.sprmtc)((java.lang.Object)(recoveredValue20));
      com.spire.presentation.packages.sprmtc recoveredValue22 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u2247__uFE34_((com.spire.presentation.packages.sprmtc)(recoveredValue21));
      ((com.spire.presentation.packages.sprxuc)(this)).spr_u00A9_ = recoveredValue22;
      com.spire.presentation.packages.sprzsc.spr_u258C__u2023_((com.spire.presentation.packages.sprcge)(recoveredValue7), (int)(32));
      super.spr_u2591_((com.spire.presentation.packages.sprbbd)(arg0));
      return;
   }

   @Override
   public void spr_u251C__uFEFF__u2014_/* $VF was: spr├﻿— */(sprsj sprsj) throws IOException {
      throw new spryad((short)80);
   }

   @Override
   public boolean spr_u2581__uFEFF__u2014_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
      switch (recoveredValue0) {
         case 14: case 24: {
         int recoveredValue1 = (int)(1);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               int recoveredValue3 = (int)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               return ((recoveredValue1 & 1) != 0);
            }
         }
         }
         default: {
         return ((0 & 1) != 0);
         }
      }
   }

   @Override
   public void spr_u2534__uFEFF__u2014_(java.io.InputStream arg0) throws java.io.IOException {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprzsc.spr_u2122__u2023_((java.io.InputStream)(arg0));
      ((com.spire.presentation.packages.sprxuc)(this)).spr_u00B6_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
      if (recoveredValue1 != 14) {
         int recoveredValue2 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
         if (recoveredValue2 != 24) {
            return;
         } else {
            return;
         }
      } else {
         com.spire.presentation.packages.sprctc recoveredValue3 = com.spire.presentation.packages.sprctc.spr_u2592__uFE34_((java.io.InputStream)(arg0));
         com.spire.presentation.packages.sprctc recoveredValue4 = recoveredValue3;
         com.spire.presentation.packages.sprmgd recoveredValue5 = ((com.spire.presentation.packages.sprctc)(recoveredValue4)).spr_u2157_();
         com.spire.presentation.packages.sprmgd recoveredValue6 = com.spire.presentation.packages.sprgwc.spr_u2158__u2023_((com.spire.presentation.packages.sprmgd)(recoveredValue5));
         ((com.spire.presentation.packages.sprxuc)(this)).spr_u2022_ = recoveredValue6;
         return;
      }
   }

   @Override
   public void spr_u2519__uFEFF__u2014_(java.io.OutputStream arg0) throws java.io.IOException {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u00B6_;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprfc recoveredValue1 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u2019_;
         byte[] recoveredValue2 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u00B6_;
         ((com.spire.presentation.packages.sprfc)(recoveredValue1)).spr_u2547__uFEFF__u2014_((byte[])(recoveredValue2));
         com.spire.presentation.packages.sprfc recoveredValue3 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u2019_;
         byte[] recoveredValue4 = ((com.spire.presentation.packages.sprfc)(recoveredValue3)).spr_u2529__uFEFF__u2014_();
         com.spire.presentation.packages.sprzsc.spr_u2440__u2023_((byte[])(recoveredValue4), (java.io.OutputStream)(arg0));
         int recoveredValue5 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
         if (recoveredValue5 != 14) {
            int recoveredValue6 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
            if (recoveredValue6 != 24) {
               int recoveredValue7 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
               if (recoveredValue7 != 15) {
                  return;
               } else {
                  com.spire.presentation.packages.sprsc recoveredValue8 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprmtc recoveredValue9 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u00A9_;
                  byte[] recoveredValue10 = com.spire.presentation.packages.sprvxc.spr_u251D__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue8), (com.spire.presentation.packages.sprmtc)(recoveredValue9), (java.io.OutputStream)(arg0));
                  ((com.spire.presentation.packages.sprxuc)(this)).spr_u2018_ = recoveredValue10;
                  return;
               }
            } else {
               com.spire.presentation.packages.spryad recoveredValue12 = new com.spire.presentation.packages.spryad((short)((short)(80)));
               throw recoveredValue12;
            }
         } else {
            com.spire.presentation.packages.sprsc recoveredValue13 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
            java.security.SecureRandom recoveredValue14 = ((com.spire.presentation.packages.sprsc)(recoveredValue13)).spr_u21C6__uFEFF__u2014_();
            com.spire.presentation.packages.sprmgd recoveredValue15 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u2022_;
            com.spire.presentation.packages.sprzmd recoveredValue16 = ((com.spire.presentation.packages.sprmgd)(recoveredValue15)).spr_u25D1_();
            com.spire.presentation.packages.sprrkd recoveredValue17 = com.spire.presentation.packages.sprgwc.spr_u21A0__u2023_((java.security.SecureRandom)(recoveredValue14), (com.spire.presentation.packages.sprzmd)(recoveredValue16), (java.io.OutputStream)(arg0));
            ((com.spire.presentation.packages.sprxuc)(this)).spr_u2026_ = recoveredValue17;
            return;
         }
      } else {
         com.spire.presentation.packages.sprfc recoveredValue18 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u2019_;
         ((com.spire.presentation.packages.sprfc)(recoveredValue18)).spr_u257D_();
         com.spire.presentation.packages.sprfc recoveredValue19 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u2019_;
         byte[] recoveredValue20 = ((com.spire.presentation.packages.sprfc)(recoveredValue19)).spr_u2529__uFEFF__u2014_();
         com.spire.presentation.packages.sprzsc.spr_u2440__u2023_((byte[])(recoveredValue20), (java.io.OutputStream)(arg0));
         int recoveredValue21 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
         if (recoveredValue21 != 14) {
            int recoveredValue22 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
            if (recoveredValue22 != 24) {
               int recoveredValue23 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
               if (recoveredValue23 != 15) {
                  return;
               } else {
                  com.spire.presentation.packages.sprsc recoveredValue24 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprmtc recoveredValue25 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u00A9_;
                  byte[] recoveredValue26 = com.spire.presentation.packages.sprvxc.spr_u251D__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue24), (com.spire.presentation.packages.sprmtc)(recoveredValue25), (java.io.OutputStream)(arg0));
                  ((com.spire.presentation.packages.sprxuc)(this)).spr_u2018_ = recoveredValue26;
                  return;
               }
            } else {
               com.spire.presentation.packages.spryad recoveredValue28 = new com.spire.presentation.packages.spryad((short)((short)(80)));
               throw recoveredValue28;
            }
         } else {
            com.spire.presentation.packages.sprsc recoveredValue29 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
            java.security.SecureRandom recoveredValue30 = ((com.spire.presentation.packages.sprsc)(recoveredValue29)).spr_u21C6__uFEFF__u2014_();
            com.spire.presentation.packages.sprmgd recoveredValue31 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u2022_;
            com.spire.presentation.packages.sprzmd recoveredValue32 = ((com.spire.presentation.packages.sprmgd)(recoveredValue31)).spr_u25D1_();
            com.spire.presentation.packages.sprrkd recoveredValue33 = com.spire.presentation.packages.sprgwc.spr_u21A0__u2023_((java.security.SecureRandom)(recoveredValue30), (com.spire.presentation.packages.sprzmd)(recoveredValue32), (java.io.OutputStream)(arg0));
            ((com.spire.presentation.packages.sprxuc)(this)).spr_u2026_ = recoveredValue33;
            return;
         }
      }
   }

   @Override
   public void spr_u2521__uFEFF__u2014_() throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
      if (recoveredValue0 != 15) {
         return;
      } else {
         com.spire.presentation.packages.spryad recoveredValue2 = new com.spire.presentation.packages.spryad((short)((short)(10)));
         throw recoveredValue2;
      }
   }

   @Override
   public void spr_u3027_(sprsj sprsj) throws IOException {
      if (!(sprsj instanceof sprxf)) {
         throw new spryad((short)80);
      }

      this.spr_u2591_/* $VF was: spr░ */(sprsj.spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */());
      this.spr_u2020_ = (sprxf)sprsj;
   }

   @Override
   public void spr_u246B__uFEFF__u2014_/* $VF was: spr⑫﻿— */(sprfrc sprfrc) throws IOException {
      throw new spryad((short)10);
   }

   @Override
   public byte[] spr_u25A1__uFEFF__u2014_() throws java.io.IOException {
      ((com.spire.presentation.packages.sprxuc)(this)).spr_u00B6_ = null;
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u00B6_;
      if (recoveredValue0 != null) {
         java.io.ByteArrayOutputStream recoveredValue2 = new java.io.ByteArrayOutputStream();
         java.io.ByteArrayOutputStream recoveredValue3 = recoveredValue2;
         byte[] recoveredValue4 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u00B6_;
         if (recoveredValue4 != null) {
            byte[] recoveredValue5 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u00B6_;
            com.spire.presentation.packages.sprzsc.spr_u2440__u2023_((byte[])(recoveredValue5), (java.io.OutputStream)(recoveredValue3));
            int recoveredValue6 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
            if (recoveredValue6 != 14) {
               int recoveredValue7 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
               if (recoveredValue7 != 24) {
                  byte[] recoveredValue8 = ((java.io.ByteArrayOutputStream)(recoveredValue3)).toByteArray();
                  return (byte[])(recoveredValue8);
               } else {
                  byte[] recoveredValue9 = ((java.io.ByteArrayOutputStream)(recoveredValue3)).toByteArray();
                  return (byte[])(recoveredValue9);
               }
            } else {
               com.spire.presentation.packages.sprzmd recoveredValue10 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u201D_;
               if (recoveredValue10 != null) {
                  com.spire.presentation.packages.sprsc recoveredValue11 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
                  java.security.SecureRandom recoveredValue12 = ((com.spire.presentation.packages.sprsc)(recoveredValue11)).spr_u21C6__uFEFF__u2014_();
                  com.spire.presentation.packages.sprzmd recoveredValue13 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprrkd recoveredValue14 = com.spire.presentation.packages.sprgwc.spr_u2022__u2023_((java.security.SecureRandom)(recoveredValue12), (com.spire.presentation.packages.sprzmd)(recoveredValue13), (java.io.OutputStream)(recoveredValue3));
                  ((com.spire.presentation.packages.sprxuc)(this)).spr_u2026_ = recoveredValue14;
                  byte[] recoveredValue15 = ((java.io.ByteArrayOutputStream)(recoveredValue3)).toByteArray();
                  return (byte[])(recoveredValue15);
               } else {
                  com.spire.presentation.packages.spryad recoveredValue17 = new com.spire.presentation.packages.spryad((short)((short)(80)));
                  throw recoveredValue17;
               }
            }
         } else {
            byte[] recoveredValue18 = com.spire.presentation.packages.sprzsc.spr_u2026_;
            com.spire.presentation.packages.sprzsc.spr_u2440__u2023_((byte[])(recoveredValue18), (java.io.OutputStream)(recoveredValue3));
            int recoveredValue19 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
            if (recoveredValue19 != 14) {
               int recoveredValue20 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
               if (recoveredValue20 != 24) {
                  byte[] recoveredValue21 = ((java.io.ByteArrayOutputStream)(recoveredValue3)).toByteArray();
                  return (byte[])(recoveredValue21);
               } else {
                  byte[] recoveredValue22 = ((java.io.ByteArrayOutputStream)(recoveredValue3)).toByteArray();
                  return (byte[])(recoveredValue22);
               }
            } else {
               com.spire.presentation.packages.sprzmd recoveredValue23 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u201D_;
               if (recoveredValue23 != null) {
                  com.spire.presentation.packages.sprsc recoveredValue24 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
                  java.security.SecureRandom recoveredValue25 = ((com.spire.presentation.packages.sprsc)(recoveredValue24)).spr_u21C6__uFEFF__u2014_();
                  com.spire.presentation.packages.sprzmd recoveredValue26 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprrkd recoveredValue27 = com.spire.presentation.packages.sprgwc.spr_u2022__u2023_((java.security.SecureRandom)(recoveredValue25), (com.spire.presentation.packages.sprzmd)(recoveredValue26), (java.io.OutputStream)(recoveredValue3));
                  ((com.spire.presentation.packages.sprxuc)(this)).spr_u2026_ = recoveredValue27;
                  byte[] recoveredValue28 = ((java.io.ByteArrayOutputStream)(recoveredValue3)).toByteArray();
                  return (byte[])(recoveredValue28);
               } else {
                  com.spire.presentation.packages.spryad recoveredValue30 = new com.spire.presentation.packages.spryad((short)((short)(80)));
                  throw recoveredValue30;
               }
            }
         }
      } else {
         boolean recoveredValue31 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u2581__uFEFF__u2014_();
         if ((recoveredValue31 ? 1 : 0) != 0) {
            java.io.ByteArrayOutputStream recoveredValue33 = new java.io.ByteArrayOutputStream();
            java.io.ByteArrayOutputStream recoveredValue34 = recoveredValue33;
            byte[] recoveredValue35 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u00B6_;
            if (recoveredValue35 != null) {
               byte[] recoveredValue36 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u00B6_;
               com.spire.presentation.packages.sprzsc.spr_u2440__u2023_((byte[])(recoveredValue36), (java.io.OutputStream)(recoveredValue34));
               int recoveredValue37 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
               if (recoveredValue37 != 14) {
                  int recoveredValue38 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
                  if (recoveredValue38 != 24) {
                     byte[] recoveredValue39 = ((java.io.ByteArrayOutputStream)(recoveredValue34)).toByteArray();
                     return (byte[])(recoveredValue39);
                  } else {
                     byte[] recoveredValue40 = ((java.io.ByteArrayOutputStream)(recoveredValue34)).toByteArray();
                     return (byte[])(recoveredValue40);
                  }
               } else {
                  com.spire.presentation.packages.sprzmd recoveredValue41 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u201D_;
                  if (recoveredValue41 != null) {
                     com.spire.presentation.packages.sprsc recoveredValue42 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
                     java.security.SecureRandom recoveredValue43 = ((com.spire.presentation.packages.sprsc)(recoveredValue42)).spr_u21C6__uFEFF__u2014_();
                     com.spire.presentation.packages.sprzmd recoveredValue44 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u201D_;
                     com.spire.presentation.packages.sprrkd recoveredValue45 = com.spire.presentation.packages.sprgwc.spr_u2022__u2023_((java.security.SecureRandom)(recoveredValue43), (com.spire.presentation.packages.sprzmd)(recoveredValue44), (java.io.OutputStream)(recoveredValue34));
                     ((com.spire.presentation.packages.sprxuc)(this)).spr_u2026_ = recoveredValue45;
                     byte[] recoveredValue46 = ((java.io.ByteArrayOutputStream)(recoveredValue34)).toByteArray();
                     return (byte[])(recoveredValue46);
                  } else {
                     com.spire.presentation.packages.spryad recoveredValue48 = new com.spire.presentation.packages.spryad((short)((short)(80)));
                     throw recoveredValue48;
                  }
               }
            } else {
               byte[] recoveredValue49 = com.spire.presentation.packages.sprzsc.spr_u2026_;
               com.spire.presentation.packages.sprzsc.spr_u2440__u2023_((byte[])(recoveredValue49), (java.io.OutputStream)(recoveredValue34));
               int recoveredValue50 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
               if (recoveredValue50 != 14) {
                  int recoveredValue51 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
                  if (recoveredValue51 != 24) {
                     byte[] recoveredValue52 = ((java.io.ByteArrayOutputStream)(recoveredValue34)).toByteArray();
                     return (byte[])(recoveredValue52);
                  } else {
                     byte[] recoveredValue53 = ((java.io.ByteArrayOutputStream)(recoveredValue34)).toByteArray();
                     return (byte[])(recoveredValue53);
                  }
               } else {
                  com.spire.presentation.packages.sprzmd recoveredValue54 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u201D_;
                  if (recoveredValue54 != null) {
                     com.spire.presentation.packages.sprsc recoveredValue55 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
                     java.security.SecureRandom recoveredValue56 = ((com.spire.presentation.packages.sprsc)(recoveredValue55)).spr_u21C6__uFEFF__u2014_();
                     com.spire.presentation.packages.sprzmd recoveredValue57 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u201D_;
                     com.spire.presentation.packages.sprrkd recoveredValue58 = com.spire.presentation.packages.sprgwc.spr_u2022__u2023_((java.security.SecureRandom)(recoveredValue56), (com.spire.presentation.packages.sprzmd)(recoveredValue57), (java.io.OutputStream)(recoveredValue34));
                     ((com.spire.presentation.packages.sprxuc)(this)).spr_u2026_ = recoveredValue58;
                     byte[] recoveredValue59 = ((java.io.ByteArrayOutputStream)(recoveredValue34)).toByteArray();
                     return (byte[])(recoveredValue59);
                  } else {
                     com.spire.presentation.packages.spryad recoveredValue61 = new com.spire.presentation.packages.spryad((short)((short)(80)));
                     throw recoveredValue61;
                  }
               }
            }
         } else {
            return (byte[])(null);
         }
      }
   }

   public sprmtc spr_u2247__uFE34_/* $VF was: spr≇︴ */(sprmtc sprmtc) throws IOException {
      if (!sprmtc.spr_u2555__uFE3B_/* $VF was: spr╕︻ */().isProbablePrime(2)) {
         throw new spryad((short)47);
      } else {
         return sprmtc;
      }
   }

   public byte[] spr_u203C__uFE34_(int arg0) throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
      if (recoveredValue0 != 14) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
         if (recoveredValue1 != 24) {
            int recoveredValue2 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u201D_;
            if (recoveredValue2 != 15) {
               byte[] recoveredValue3 = new byte[arg0];
               return (byte[])(recoveredValue3);
            } else {
               byte[] recoveredValue4 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u2018_;
               return (byte[])(recoveredValue4);
            }
         } else {
            com.spire.presentation.packages.spryad recoveredValue6 = new com.spire.presentation.packages.spryad((short)((short)(80)));
            throw recoveredValue6;
         }
      } else {
         com.spire.presentation.packages.sprrkd recoveredValue7 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u2026_;
         if (recoveredValue7 == null) {
            com.spire.presentation.packages.spryad recoveredValue9 = new com.spire.presentation.packages.spryad((short)((short)(80)));
            throw recoveredValue9;
         } else {
            com.spire.presentation.packages.sprmgd recoveredValue10 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u2022_;
            com.spire.presentation.packages.sprrkd recoveredValue11 = ((com.spire.presentation.packages.sprxuc)(this)).spr_u2026_;
            byte[] recoveredValue12 = com.spire.presentation.packages.sprgwc.spr_u2508__u2023_((com.spire.presentation.packages.sprmgd)(recoveredValue10), (com.spire.presentation.packages.sprrkd)(recoveredValue11));
            return (byte[])(recoveredValue12);
         }
      }
   }
}
