package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class spronk {
   private static final Set<Character> spr_u203C_ = new sprhik();
   private final ArrayList<Object> spr_u201D_ = new ArrayList<>();
   private boolean spr_u2031_ = false;

   public static com.spire.presentation.packages.spronk spr_u257A__u2440_(java.io.InputStream arg0, int arg1) throws java.io.IOException {
      java.lang.Object recoveredValue0 = null;
      java.io.ByteArrayOutputStream recoveredValue2 = new java.io.ByteArrayOutputStream();
      com.spire.presentation.packages.spronk recoveredValue3 = com.spire.presentation.packages.spronk.spr_u2030__u2440_((java.io.InputStream)(arg0), (com.spire.presentation.packages.spronk)((com.spire.presentation.packages.spronk)(recoveredValue0)), (java.io.ByteArrayOutputStream)(recoveredValue2), (int)(arg1));
      return (com.spire.presentation.packages.spronk)(recoveredValue3);
   }

   public spronk spr_u2122__u2444_/* $VF was: spr™⑄ */(int i) {
      return (spronk)this.spr_u201D_.get(i);
   }

   public sprhbh spr_u2449__u2440_/* $VF was: spr⑉⑀ */() {
      sprvxg sprvxg = sprhbh.spr_u244A__u232C_/* $VF was: spr⑊⌬ */();
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         iterator1 = iterator;
         sprvxg.spr_u2586__u232C_/* $VF was: spr▆⌬ */(iterator.next());
      }

      return sprvxg.spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   public void spr_u2122__u233E_/* $VF was: spr™⌾ */(Object object) {
      this.spr_u201D_.add(object);
   }

   public spronk(List<Object> list) {
      this.spr_u201D_.addAll(list);
   }

   public String spr_u2542__u2440_/* $VF was: spr╂⑀ */(int i) {
      Object object;
      return (object = this.spr_u201D_.get(i)) instanceof byte[] ? sprkoe.spr_u2102__u201D_/* $VF was: sprℂ” */((byte[])object) : this.spr_u201D_.get(i).toString();
   }

   public boolean spr_uFEFF__u2014__u2444_/* $VF was: spr﻿—⑄ */() {
      return this.spr_u2031_;
   }

   public spronk spr_u2583__u2440_/* $VF was: spr▃⑀ */(String... astring) {
      HashSet hashset;
      (hashset = new HashSet()).addAll(Arrays.asList(astring));
      spronk spronk = new spronk();
      Iterator iterator = this.spr_u201D_.iterator();

      label32:
      while (true) {
         Iterator iterator1 = iterator;

         Object object;
         while (true) {
            if (!iterator1.hasNext()) {
               return spronk;
            }

            object = iterator.next();
            if (hashset.contains(object.toString())) {
               iterator1 = iterator;
            } else {
               if (!(object instanceof spronk)) {
                  spronk.spr_u201D_.add(object);
                  continue label32;
               }

               if (((spronk)object).spr_u201D_.isEmpty()) {
                  break;
               }

               String s = ((spronk)object).spr_u201D_.get(0).toString();
               if (!hashset.contains(s)) {
                  break;
               }

               iterator1 = iterator;
            }
         }

         spronk.spr_u201D_.add(((spronk)object).spr_u2583__u2440_/* $VF was: spr▃⑀ */(astring));
      }
   }

   public Object spr_u2557__u2018_/* $VF was: spr╗‘ */(int i) {
      return this.spr_u201D_.get(i);
   }

   public spronk spr_u2504__u2440_/* $VF was: spr┄⑀ */(String s) {
      Iterator iterator = this.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         Object object;
         if ((object = iterator.next()) instanceof spronk && ((spronk)object).spr_u2595__u2440_/* $VF was: spr▕⑀ */(s)) {
            return (spronk)object;
         }
      }

      throw new IllegalArgumentException(
         new StringBuilder()
            .insert(0, sprsxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("F^HZF\u001f"))
            .append(s)
            .append(sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\\iX(Eg_(Mg^fO"))
            .toString()
      );
   }

   public spronk spr_u250F__u2440_/* $VF was: spr┏⑀ */(String s) {
      Iterator iterator = this.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         Object object;
         if ((object = iterator.next()) instanceof spronk && ((spronk)object).spr_u2595__u2440_/* $VF was: spr▕⑀ */(s)) {
            return (spronk)object;
         }
      }

      return null;
   }

   public byte[] spr_u2587__u201D_/* $VF was: spr▇” */(int i) {
      return (byte[])this.spr_u201D_.get(i);
   }

   public static sprvik spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprvik();
   }

   public byte[] spr_u00B6__u2444_/* $VF was: spr¶⑄ */() {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      try {
         this.spr_u00AE__u2444_/* $VF was: spr®⑄ */(bytearrayoutputstream);
      } catch (Exception exception) {
         throw new spreah(exception.getMessage(), exception);
      }

      return bytearrayoutputstream.toByteArray();
   }

   public List<Object> spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return this.spr_u201D_;
   }

   public spronk spr_u244A__u2440_/* $VF was: spr⑊⑀ */(String... astring) {
      HashSet hashset;
      (hashset = new HashSet()).addAll(Arrays.asList(astring));
      spronk spronk = new spronk();
      Iterator iterator = this.spr_u201D_.iterator();

      label32:
      while (true) {
         Iterator iterator1 = iterator;

         Object object;
         while (true) {
            if (!iterator1.hasNext()) {
               return spronk;
            }

            if ((object = iterator.next()) instanceof spronk) {
               if (((spronk)object).spr_u201D_.isEmpty()) {
                  break;
               }

               String s = ((spronk)object).spr_u201D_.get(0).toString();
               if (hashset.contains(s)) {
                  break;
               }

               iterator1 = iterator;
            } else {
               if (hashset.contains(object.toString())) {
                  spronk.spr_u201D_.add(object);
                  continue label32;
               }

               iterator1 = iterator;
            }
         }

         spronk.spr_u201D_.add(object);
      }
   }

   public boolean spr_u2595__u2440_/* $VF was: spr▕⑀ */(String s) {
      if (this.spr_u201D_.isEmpty()) {
         throw new IllegalArgumentException(sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("x%np[zN{XaDf\u000baX(Ne[|R"));
      }

      Object object;
      return (!((object = this.spr_u201D_.get(0)) instanceof String) && !(object instanceof sprtok)
            ? sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object)
            : object.toString())
         .equals(s);
   }

   public int spr_u258F__u2440_/* $VF was: spr▏⑀ */(int i) {
      return Integer.parseInt(this.spr_u2542__u2440_/* $VF was: spr╂⑀ */(i));
   }

   public spronk() {
   }

   public void spr_u00AE__u2444_/* $VF was: spr®⑄ */(OutputStream outputstream) throws IOException {
      outputstream.write(40);
      boolean flag = false;
      Iterator iterator = this.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         Object object;
         if ((object = iterator.next()) instanceof sprtok) {
            String s;
            String s3 = s = sprtok.spr_u2328__u2440_/* $VF was: spr⌨⑀ */((sprtok)object);
            outputstream.write(sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(Integer.toString(s.length())));
            outputstream.write(58);
            outputstream.write(sprkoe.spr_u2026__u2021_/* $VF was: spr…‡ */(s3));
         } else if (object instanceof String) {
            String s1;
            String s2 = s1 = (String)object;
            outputstream.write(sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(Integer.toString(s1.length())));
            outputstream.write(58);
            outputstream.write(sprkoe.spr_u2026__u2021_/* $VF was: spr…‡ */(s2));
         } else if (object instanceof byte[]) {
            byte[] abyte = (byte[])object;
            outputstream.write(sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(Integer.toString(abyte.length)));
            outputstream.write(58);
            outputstream.write(abyte);
         } else {
            if (!(object instanceof spronk)) {
               throw new IllegalStateException(
                  new StringBuilder()
                     .insert(0, sprsxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("JDWKQNSO[\nKSOO\u001f"))
                     .append(object.getClass().getName())
                     .append(sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("(Bf\u000b~Jd^m\u000bdB{_"))
                     .toString()
               );
            }

            ((spronk)object).spr_u00AE__u2444_/* $VF was: spr®⑄ */(outputstream);
         }
      }

      outputstream.write(41);
      outputstream.flush();
   }

   public static spronk spr_u253E__u2440_/* $VF was: spr┾⑀ */(byte[] abyte, int i) throws IOException {
      return spr_u257A__u2440_/* $VF was: spr╺⑀ */(new ByteArrayInputStream(abyte), i);
   }

   public static java.util.ArrayList spr_u222C__u2444_(com.spire.presentation.packages.spronk arg0) {
      java.util.ArrayList recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }

   private static com.spire.presentation.packages.spronk spr_u2030__u2440_(java.io.InputStream arg0, com.spire.presentation.packages.spronk arg1, java.io.ByteArrayOutputStream arg2, int arg3) throws java.io.IOException {
      java.lang.Object recoveredValue0 = null;
      java.io.ByteArrayOutputStream recoveredValue7;
      joinrecoveredValue1: {
if (arg2 != null) {
         recoveredValue7 = (java.io.ByteArrayOutputStream)(arg2);
         break joinrecoveredValue1;
      } else {
         java.io.ByteArrayOutputStream recoveredValue4 = new java.io.ByteArrayOutputStream();
         java.io.ByteArrayOutputStream recoveredValue5 = recoveredValue4;
         recoveredValue7 = (java.io.ByteArrayOutputStream)(recoveredValue5);
         break joinrecoveredValue1;
      }
      }
      try {
         int recoveredValue8 = arg3 + (-1);
         if (!(recoveredValue8 >= 0)) {
            java.lang.IllegalStateException recoveredValue12 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprsxy.spr_u2156__u201C_((java.lang.String)(("l\u0007zROXZYLCPD\u001fOGIZO[O[\nRKGCR_R\n[OO^W"))))));
            throw recoveredValue12;
         }
         int recoveredValue13 = 0;
         com.spire.presentation.packages.spronk recoveredValue14 = (com.spire.presentation.packages.spronk)(arg1);
         int recoveredValue15 = (int)(recoveredValue8);
         int recoveredValue16 = (int)(recoveredValue13);
         looprecoveredValue17: while (true) {
            com.spire.presentation.packages.spronk recoveredValue18 = (com.spire.presentation.packages.spronk)(recoveredValue14);
            int recoveredValue19 = (int)(recoveredValue15);
            int recoveredValue20 = (int)(recoveredValue16);
            java.io.InputStream recoveredValue21 = (java.io.InputStream)(arg0);
            looprecoveredValue22: while (true) {
               java.util.Set recoveredValue23 = com.spire.presentation.packages.spronk.spr_u203C_;
               int recoveredValue24 = com.spire.presentation.packages.spronk.spr_u3180__u2440_((java.io.InputStream)(recoveredValue21), (java.io.ByteArrayOutputStream)(recoveredValue7), (java.util.Set)(recoveredValue23));
               int recoveredValue25 = recoveredValue24;
               if (recoveredValue24 != 58) {
                  int recoveredValue26 = ((java.io.ByteArrayOutputStream)(recoveredValue7)).size();
                  if (recoveredValue26 <= 0) {
                     if (recoveredValue25 != 40) {
                        if (recoveredValue25 != 35) {
                           if (recoveredValue25 != 34) {
                              if (!(recoveredValue25 != 41)) {
                                 com.spire.presentation.packages.spronk recoveredValue27 = recoveredValue18;
                                 return (com.spire.presentation.packages.spronk)(recoveredValue27);
                              }
                              if (recoveredValue25 != -1) {
                                 com.spire.presentation.packages.spronk recoveredValue28 = (com.spire.presentation.packages.spronk)(recoveredValue18);
                                 int recoveredValue29 = (int)(recoveredValue19);
                                 int recoveredValue30 = (int)(recoveredValue25);
                                 recoveredValue14 = recoveredValue28;
                                 recoveredValue15 = recoveredValue29;
                                 recoveredValue16 = recoveredValue30;
                                 continue looprecoveredValue17;
                              } else {
                                 int recoveredValue31 = recoveredValue19 + (1);
                                 return (com.spire.presentation.packages.spronk)(recoveredValue18);
                              }
                           } else {
                              int recoveredValue32 = com.spire.presentation.packages.spronk.spr_u2532__u2440_((java.io.InputStream)(arg0), (java.io.ByteArrayOutputStream)(recoveredValue7), (char)((char)(34)));
                              com.spire.presentation.packages.sprtok recoveredValue36 = new com.spire.presentation.packages.sprtok((java.lang.String)((com.spire.presentation.packages.sprkoe.spr_u25D1__u2019_((byte[])((((java.io.ByteArrayOutputStream)(recoveredValue7)).toByteArray()))))));
                              ((com.spire.presentation.packages.spronk)(recoveredValue18)).spr_u2122__u233E_((java.lang.Object)(recoveredValue36));
                              com.spire.presentation.packages.spronk recoveredValue37 = (com.spire.presentation.packages.spronk)(recoveredValue18);
                              int recoveredValue38 = (int)(recoveredValue19);
                              int recoveredValue39 = (int)(recoveredValue25);
                              java.io.InputStream recoveredValue40 = (java.io.InputStream)(arg0);
                              recoveredValue18 = recoveredValue37;
                              recoveredValue19 = recoveredValue38;
                              recoveredValue20 = recoveredValue39;
                              recoveredValue21 = recoveredValue40;
                              continue looprecoveredValue22;
                           }
                        } else {
                           com.spire.presentation.packages.spronk.spr_u222C__u2440_((java.io.InputStream)(arg0), (java.io.ByteArrayOutputStream)(recoveredValue7), (char)((char)(35)));
                           byte[] recoveredValue41 = ((java.io.ByteArrayOutputStream)(recoveredValue7)).toByteArray();
                           java.lang.String recoveredValue42 = com.spire.presentation.packages.sprkoe.spr_u25D1__u2019_((byte[])(recoveredValue41));
                           byte[] recoveredValue43 = com.spire.presentation.packages.sprfqe.spr_u250A__u201D_((java.lang.String)(recoveredValue42));
                           ((com.spire.presentation.packages.spronk)(recoveredValue18)).spr_u2122__u233E_((java.lang.Object)(recoveredValue43));
                           com.spire.presentation.packages.spronk recoveredValue44 = (com.spire.presentation.packages.spronk)(recoveredValue18);
                           int recoveredValue45 = (int)(recoveredValue19);
                           int recoveredValue46 = (int)(recoveredValue25);
                           java.io.InputStream recoveredValue47 = (java.io.InputStream)(arg0);
                           recoveredValue18 = recoveredValue44;
                           recoveredValue19 = recoveredValue45;
                           recoveredValue20 = recoveredValue46;
                           recoveredValue21 = recoveredValue47;
                           continue looprecoveredValue22;
                        }
                     } else {
                        if (!(recoveredValue18 != null)) {
                           com.spire.presentation.packages.spronk recoveredValue49 = new com.spire.presentation.packages.spronk();
                           com.spire.presentation.packages.spronk recoveredValue50 = recoveredValue49;
                           com.spire.presentation.packages.spronk recoveredValue51 = com.spire.presentation.packages.spronk.spr_u2030__u2440_((java.io.InputStream)(arg0), (com.spire.presentation.packages.spronk)(recoveredValue50), (java.io.ByteArrayOutputStream)(recoveredValue7), (int)(recoveredValue19));
                           com.spire.presentation.packages.spronk recoveredValue52 = recoveredValue50;
                           return (com.spire.presentation.packages.spronk)(recoveredValue52);
                        }
                        com.spire.presentation.packages.spronk recoveredValue54 = new com.spire.presentation.packages.spronk();
                        com.spire.presentation.packages.spronk recoveredValue55 = com.spire.presentation.packages.spronk.spr_u2030__u2440_((java.io.InputStream)(arg0), (com.spire.presentation.packages.spronk)(recoveredValue54), (java.io.ByteArrayOutputStream)(recoveredValue7), (int)(recoveredValue19));
                        ((com.spire.presentation.packages.spronk)(recoveredValue18)).spr_u2122__u233E_((java.lang.Object)(recoveredValue55));
                        com.spire.presentation.packages.spronk recoveredValue56 = (com.spire.presentation.packages.spronk)(recoveredValue18);
                        int recoveredValue57 = (int)(recoveredValue19);
                        int recoveredValue58 = (int)(recoveredValue25);
                        java.io.InputStream recoveredValue59 = (java.io.InputStream)(arg0);
                        recoveredValue18 = recoveredValue56;
                        recoveredValue19 = recoveredValue57;
                        recoveredValue20 = recoveredValue58;
                        recoveredValue21 = recoveredValue59;
                        continue looprecoveredValue22;
                     }
                  } else {
                     byte[] recoveredValue60 = ((java.io.ByteArrayOutputStream)(recoveredValue7)).toByteArray();
                     java.lang.String recoveredValue61 = com.spire.presentation.packages.sprkoe.spr_u25D1__u2019_((byte[])(recoveredValue60));
                     ((com.spire.presentation.packages.spronk)(recoveredValue18)).spr_u2122__u233E_((java.lang.Object)(recoveredValue61));
                     if (recoveredValue25 != 40) {
                        if (recoveredValue25 != 35) {
                           if (recoveredValue25 != 34) {
                              if (!(recoveredValue25 != 41)) {
                                 com.spire.presentation.packages.spronk recoveredValue62 = recoveredValue18;
                                 return (com.spire.presentation.packages.spronk)(recoveredValue62);
                              }
                              if (recoveredValue25 != -1) {
                                 com.spire.presentation.packages.spronk recoveredValue63 = (com.spire.presentation.packages.spronk)(recoveredValue18);
                                 int recoveredValue64 = (int)(recoveredValue19);
                                 int recoveredValue65 = (int)(recoveredValue25);
                                 recoveredValue14 = recoveredValue63;
                                 recoveredValue15 = recoveredValue64;
                                 recoveredValue16 = recoveredValue65;
                                 continue looprecoveredValue17;
                              } else {
                                 int recoveredValue66 = recoveredValue19 + (1);
                                 return (com.spire.presentation.packages.spronk)(recoveredValue18);
                              }
                           } else {
                              int recoveredValue67 = com.spire.presentation.packages.spronk.spr_u2532__u2440_((java.io.InputStream)(arg0), (java.io.ByteArrayOutputStream)(recoveredValue7), (char)((char)(34)));
                              com.spire.presentation.packages.sprtok recoveredValue71 = new com.spire.presentation.packages.sprtok((java.lang.String)((com.spire.presentation.packages.sprkoe.spr_u25D1__u2019_((byte[])((((java.io.ByteArrayOutputStream)(recoveredValue7)).toByteArray()))))));
                              ((com.spire.presentation.packages.spronk)(recoveredValue18)).spr_u2122__u233E_((java.lang.Object)(recoveredValue71));
                              com.spire.presentation.packages.spronk recoveredValue72 = (com.spire.presentation.packages.spronk)(recoveredValue18);
                              int recoveredValue73 = (int)(recoveredValue19);
                              int recoveredValue74 = (int)(recoveredValue25);
                              java.io.InputStream recoveredValue75 = (java.io.InputStream)(arg0);
                              recoveredValue18 = recoveredValue72;
                              recoveredValue19 = recoveredValue73;
                              recoveredValue20 = recoveredValue74;
                              recoveredValue21 = recoveredValue75;
                              continue looprecoveredValue22;
                           }
                        } else {
                           com.spire.presentation.packages.spronk.spr_u222C__u2440_((java.io.InputStream)(arg0), (java.io.ByteArrayOutputStream)(recoveredValue7), (char)((char)(35)));
                           byte[] recoveredValue76 = ((java.io.ByteArrayOutputStream)(recoveredValue7)).toByteArray();
                           java.lang.String recoveredValue77 = com.spire.presentation.packages.sprkoe.spr_u25D1__u2019_((byte[])(recoveredValue76));
                           byte[] recoveredValue78 = com.spire.presentation.packages.sprfqe.spr_u250A__u201D_((java.lang.String)(recoveredValue77));
                           ((com.spire.presentation.packages.spronk)(recoveredValue18)).spr_u2122__u233E_((java.lang.Object)(recoveredValue78));
                           com.spire.presentation.packages.spronk recoveredValue79 = (com.spire.presentation.packages.spronk)(recoveredValue18);
                           int recoveredValue80 = (int)(recoveredValue19);
                           int recoveredValue81 = (int)(recoveredValue25);
                           java.io.InputStream recoveredValue82 = (java.io.InputStream)(arg0);
                           recoveredValue18 = recoveredValue79;
                           recoveredValue19 = recoveredValue80;
                           recoveredValue20 = recoveredValue81;
                           recoveredValue21 = recoveredValue82;
                           continue looprecoveredValue22;
                        }
                     } else {
                        if (!(recoveredValue18 != null)) {
                           com.spire.presentation.packages.spronk recoveredValue84 = new com.spire.presentation.packages.spronk();
                           com.spire.presentation.packages.spronk recoveredValue85 = recoveredValue84;
                           com.spire.presentation.packages.spronk recoveredValue86 = com.spire.presentation.packages.spronk.spr_u2030__u2440_((java.io.InputStream)(arg0), (com.spire.presentation.packages.spronk)(recoveredValue85), (java.io.ByteArrayOutputStream)(recoveredValue7), (int)(recoveredValue19));
                           com.spire.presentation.packages.spronk recoveredValue87 = recoveredValue85;
                           return (com.spire.presentation.packages.spronk)(recoveredValue87);
                        }
                        com.spire.presentation.packages.spronk recoveredValue89 = new com.spire.presentation.packages.spronk();
                        com.spire.presentation.packages.spronk recoveredValue90 = com.spire.presentation.packages.spronk.spr_u2030__u2440_((java.io.InputStream)(arg0), (com.spire.presentation.packages.spronk)(recoveredValue89), (java.io.ByteArrayOutputStream)(recoveredValue7), (int)(recoveredValue19));
                        ((com.spire.presentation.packages.spronk)(recoveredValue18)).spr_u2122__u233E_((java.lang.Object)(recoveredValue90));
                        com.spire.presentation.packages.spronk recoveredValue91 = (com.spire.presentation.packages.spronk)(recoveredValue18);
                        int recoveredValue92 = (int)(recoveredValue19);
                        int recoveredValue93 = (int)(recoveredValue25);
                        java.io.InputStream recoveredValue94 = (java.io.InputStream)(arg0);
                        recoveredValue18 = recoveredValue91;
                        recoveredValue19 = recoveredValue92;
                        recoveredValue20 = recoveredValue93;
                        recoveredValue21 = recoveredValue94;
                        continue looprecoveredValue22;
                     }
                  }
               } else {
                  byte[] recoveredValue95 = ((java.io.ByteArrayOutputStream)(recoveredValue7)).toByteArray();
                  java.lang.String recoveredValue96 = com.spire.presentation.packages.sprkoe.spr_u25D1__u2019_((byte[])(recoveredValue95));
                  int recoveredValue97 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue96));
                  int recoveredValue98 = recoveredValue97;
                  byte[] recoveredValue99 = new byte[recoveredValue97];
                  byte[] recoveredValue100 = recoveredValue99;
                  int recoveredValue101 = com.spire.presentation.packages.sprkqe.spr_u222F__u201D_((java.io.InputStream)(arg0), (byte[])(recoveredValue100));
                  ((com.spire.presentation.packages.spronk)(recoveredValue18)).spr_u2122__u233E_((java.lang.Object)(recoveredValue100));
                  recoveredValue18.spr_u2502__u2440_((boolean)(((1 & 1) != 0)));
                  com.spire.presentation.packages.spronk recoveredValue102 = (com.spire.presentation.packages.spronk)(recoveredValue18);
                  int recoveredValue103 = (int)(recoveredValue19);
                  int recoveredValue104 = (int)(recoveredValue25);
                  java.io.InputStream recoveredValue105 = (java.io.InputStream)(arg0);
                  recoveredValue18 = recoveredValue102;
                  recoveredValue19 = recoveredValue103;
                  recoveredValue20 = recoveredValue104;
                  recoveredValue21 = recoveredValue105;
                  continue looprecoveredValue22;
               }
            }
         }
      } catch (java.lang.Throwable recoveredValue106) {
         throw recoveredValue106;
      }
   }

   private void spr_u2502__u2440_(boolean arg0) {
      ((com.spire.presentation.packages.spronk)(this)).spr_u2031_ = arg0;
      return;
   }

   private static int spr_u2532__u2440_(java.io.InputStream arg0, java.io.ByteArrayOutputStream arg1, char arg2) throws java.io.IOException {
      ((java.io.ByteArrayOutputStream)(arg1)).reset();
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      java.io.InputStream recoveredValue2 = (java.io.InputStream)(arg0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((java.io.InputStream)(recoveredValue2)).read();
         int recoveredValue5 = recoveredValue4;
         if (recoveredValue4 <= -1) {
            return (int)(-1);
         } else {
            if (recoveredValue1 == 0) {
               if (recoveredValue5 != 10) {
                  if (!(arg2 != recoveredValue5)) {
                     return (int)(recoveredValue5);
                  }
                  ((java.io.ByteArrayOutputStream)(arg1)).write((int)(recoveredValue5));
                  int recoveredValue6 = (int)(recoveredValue1);
                  java.io.InputStream recoveredValue7 = (java.io.InputStream)(arg0);
                  recoveredValue1 = recoveredValue6;
                  recoveredValue2 = recoveredValue7;
                  continue looprecoveredValue3;
               } else {
                  int recoveredValue8 = 1;
                  int recoveredValue9 = (int)(recoveredValue8);
                  java.io.InputStream recoveredValue10 = (java.io.InputStream)(arg0);
                  recoveredValue1 = recoveredValue9;
                  recoveredValue2 = recoveredValue10;
                  continue looprecoveredValue3;
               }
            } else {
               if (recoveredValue5 > 32) {
                  if (recoveredValue5 != 10) {
                     if (!(arg2 != recoveredValue5)) {
                        return (int)(recoveredValue5);
                     }
                     ((java.io.ByteArrayOutputStream)(arg1)).write((int)(recoveredValue5));
                     int recoveredValue11 = (int)(recoveredValue1);
                     java.io.InputStream recoveredValue12 = (java.io.InputStream)(arg0);
                     recoveredValue1 = recoveredValue11;
                     recoveredValue2 = recoveredValue12;
                     continue looprecoveredValue3;
                  } else {
                     int recoveredValue13 = 1;
                     int recoveredValue14 = (int)(recoveredValue13);
                     java.io.InputStream recoveredValue15 = (java.io.InputStream)(arg0);
                     recoveredValue1 = recoveredValue14;
                     recoveredValue2 = recoveredValue15;
                     continue looprecoveredValue3;
                  }
               } else {
                  int recoveredValue16 = 0;
                  int recoveredValue17 = (int)(recoveredValue16);
                  java.io.InputStream recoveredValue18 = (java.io.InputStream)(arg0);
                  recoveredValue1 = recoveredValue17;
                  recoveredValue2 = recoveredValue18;
                  continue looprecoveredValue3;
               }
            }
         }
      }
   }

   private static int spr_u3180__u2440_(java.io.InputStream arg0, java.io.ByteArrayOutputStream arg1, java.util.Set<java.lang.Character> arg2) throws java.io.IOException {
      ((java.io.ByteArrayOutputStream)(arg1)).reset();
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      java.io.InputStream recoveredValue2 = (java.io.InputStream)(arg0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((java.io.InputStream)(recoveredValue2)).read();
         int recoveredValue5 = recoveredValue4;
         if (recoveredValue4 <= -1) {
            return (int)(-1);
         } else {
            if (recoveredValue1 == 0) {
               if (recoveredValue5 != 10) {
                  char recoveredValue6 = (char)(recoveredValue5);
                  java.lang.Character recoveredValue7 = com.spire.presentation.packages.sprsze.spr_u00B6__u222C_((char)(recoveredValue6));
                  boolean recoveredValue8 = ((java.util.Set)(arg2)).contains((java.lang.Object)(recoveredValue7));
                  if (!((recoveredValue8 ? 1 : 0) == 0)) {
                     return (int)(recoveredValue5);
                  }
                  ((java.io.ByteArrayOutputStream)(arg1)).write((int)(recoveredValue5));
                  int recoveredValue9 = (int)(recoveredValue1);
                  java.io.InputStream recoveredValue10 = (java.io.InputStream)(arg0);
                  recoveredValue1 = recoveredValue9;
                  recoveredValue2 = recoveredValue10;
                  continue looprecoveredValue3;
               } else {
                  int recoveredValue11 = 1;
                  int recoveredValue12 = (int)(recoveredValue11);
                  java.io.InputStream recoveredValue13 = (java.io.InputStream)(arg0);
                  recoveredValue1 = recoveredValue12;
                  recoveredValue2 = recoveredValue13;
                  continue looprecoveredValue3;
               }
            } else {
               if (recoveredValue5 > 32) {
                  if (recoveredValue5 != 10) {
                     char recoveredValue14 = (char)(recoveredValue5);
                     java.lang.Character recoveredValue15 = com.spire.presentation.packages.sprsze.spr_u00B6__u222C_((char)(recoveredValue14));
                     boolean recoveredValue16 = ((java.util.Set)(arg2)).contains((java.lang.Object)(recoveredValue15));
                     if (!((recoveredValue16 ? 1 : 0) == 0)) {
                        return (int)(recoveredValue5);
                     }
                     ((java.io.ByteArrayOutputStream)(arg1)).write((int)(recoveredValue5));
                     int recoveredValue17 = (int)(recoveredValue1);
                     java.io.InputStream recoveredValue18 = (java.io.InputStream)(arg0);
                     recoveredValue1 = recoveredValue17;
                     recoveredValue2 = recoveredValue18;
                     continue looprecoveredValue3;
                  } else {
                     int recoveredValue19 = 1;
                     int recoveredValue20 = (int)(recoveredValue19);
                     java.io.InputStream recoveredValue21 = (java.io.InputStream)(arg0);
                     recoveredValue1 = recoveredValue20;
                     recoveredValue2 = recoveredValue21;
                     continue looprecoveredValue3;
                  }
               } else {
                  int recoveredValue22 = 0;
                  int recoveredValue23 = (int)(recoveredValue22);
                  java.io.InputStream recoveredValue24 = (java.io.InputStream)(arg0);
                  recoveredValue1 = recoveredValue23;
                  recoveredValue2 = recoveredValue24;
                  continue looprecoveredValue3;
               }
            }
         }
      }
   }

   private static void spr_u222C__u2440_(java.io.InputStream arg0, java.io.ByteArrayOutputStream arg1, char arg2) throws java.io.IOException {
      ((java.io.ByteArrayOutputStream)(arg1)).reset();
      java.io.InputStream recoveredValue0 = (java.io.InputStream)(arg0);
      looprecoveredValue1: while (true) {
         int recoveredValue2 = ((java.io.InputStream)(recoveredValue0)).read();
         int recoveredValue3 = recoveredValue2;
         if (recoveredValue2 <= -1) {
            return;
         } else {
            if (recoveredValue3 > 32) {
               if (!(recoveredValue3 != arg2)) {
                  return;
               }
               ((java.io.ByteArrayOutputStream)(arg1)).write((int)(recoveredValue3));
               java.io.InputStream recoveredValue4 = (java.io.InputStream)(arg0);
               recoveredValue0 = recoveredValue4;
               continue looprecoveredValue1;
            } else {
               java.io.InputStream recoveredValue5 = (java.io.InputStream)(arg0);
               recoveredValue0 = recoveredValue5;
               continue looprecoveredValue1;
            }
         }
      }
   }
}
