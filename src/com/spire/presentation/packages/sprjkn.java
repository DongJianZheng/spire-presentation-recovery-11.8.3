package com.spire.presentation.packages;

@sprtea
public class sprjkn {
   private static String spr_u201D_ = null;
   private static boolean spr_u2031_;

   public static com.spire.presentation.packages.sprfu spr_u253A__u2506_() {
      com.spire.presentation.packages.sprfu recoveredValue0 = com.spire.presentation.packages.sprjkn.spr_u3028__u2506_();
      return (com.spire.presentation.packages.sprfu)(recoveredValue0);
   }

   public static String spr_u2022__u2507_/* $VF was: spr•┇ */(int i, String s, String s1) {
      s = s.toLowerCase();
      String s2;
      switch (i) {
         case 0:

            if ("i386".equals(s)) {
               s = "x86";
            } else if ("amd64".equals(s)) {
               s = "x64";
            }

            s2 = new StringBuilder().insert(0, "win-").append(s).toString();
            break;
         case 1:
            if ("x86".equals(s)) {
               s = "i386";
            } else if ("x86_64".equals(s) || "amd64".equals(s)) {
               s = "x64";
            }

            s2 = new StringBuilder().insert(0, "linux-").append(s).toString();
            break;
         case 2:
         case 4:
            s2 = "osx";
            break;
         case 3:
            s2 = new StringBuilder().insert(0, "sunos-").append(s).toString();
            break;
         default:
            s2 = s1.toLowerCase();
            if ("x86".equals(s)) {
               s = "i386";
            }

            if ("x86_64".equals(s)) {
               s = "amd64";
            }

            if ("powerpc".equals(s)) {
               s = "ppc";
            }

            int j;
            if ((j = s2.indexOf(" ")) != -1) {
               s2 = s2.substring(0, j);
            }

            s2 = new StringBuilder().insert(0, s2).append("-").append(s).toString();
      }

      return new StringBuilder().insert(0, "/com/spire/doc/harfbuzzsharp/").append(s2).toString();
   }

   
       public static boolean spr_u2584__u2022_() {
      boolean recoveredValue0 = com.spire.presentation.packages.sprjkn.spr_u2023__u2507_();
      return recoveredValue0;
   }

   private static boolean spr_u2023__u2507_() {
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprjkn.spr_u201D_;
      java.lang.String recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         return ((1 & 1) != 0);
      } else {
         boolean recoveredValue2 = com.spire.presentation.packages.sprjkn.spr_u2031_;
         if ((recoveredValue2 ? 1 : 0) == 0) {
            return ((1 & 1) != 0);
         } else {
            java.io.File recoveredValue4 = new java.io.File((java.lang.String)(recoveredValue1));
            java.io.File recoveredValue5 = recoveredValue4;
            boolean recoveredValue6 = ((java.io.File)(recoveredValue4)).delete();
            if (!((recoveredValue6 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprjkn.spr_u201D_ = null;
               com.spire.presentation.packages.sprjkn.spr_u2031_ = ((0 & 1) != 0);
               return ((1 & 1) != 0);
            }
            try {
               java.lang.Class recoveredValue7 = com.sun.jna.Native.class;
               java.lang.ClassLoader recoveredValue8 = ((java.lang.Class)(recoveredValue7)).getClassLoader();
               java.lang.ClassLoader recoveredValue9 = recoveredValue8;
               java.lang.Class recoveredValue10 = java.lang.ClassLoader.class;
               java.lang.String recoveredValue11 = "nativeLibraries";
               java.lang.reflect.Field recoveredValue12 = ((java.lang.Class)(recoveredValue10)).getDeclaredField((java.lang.String)(recoveredValue11));
               java.lang.reflect.Field recoveredValue13 = recoveredValue12;
               ((java.lang.reflect.Field)(recoveredValue13)).setAccessible((boolean)(((1 & 1) != 0)));
               java.lang.Object recoveredValue14 = ((java.lang.reflect.Field)(recoveredValue13)).get((java.lang.Object)(recoveredValue9));
               java.util.List recoveredValue15 = (java.util.List)((java.lang.Object)(recoveredValue14));
               java.util.Iterator recoveredValue16 = ((java.util.List)(recoveredValue15)).iterator();
               java.util.Iterator recoveredValue17 = recoveredValue16;
               java.lang.reflect.Field recoveredValue18 = (java.lang.reflect.Field)(recoveredValue13);
               looprecoveredValue19: while (true) {
                  boolean recoveredValue20 = ((java.util.Iterator)(recoveredValue17)).hasNext();
                  if (!((recoveredValue20 ? 1 : 0) != 0)) {
                     return ((0 & 1) != 0);
                  }
                  java.lang.Object recoveredValue21 = ((java.util.Iterator)(recoveredValue17)).next();
                  java.lang.Object recoveredValue22 = recoveredValue21;
                  java.lang.Class recoveredValue23 = ((java.lang.Object)(recoveredValue21)).getClass();
                  java.lang.String recoveredValue24 = "name";
                  java.lang.reflect.Field recoveredValue25 = ((java.lang.Class)(recoveredValue23)).getDeclaredField((java.lang.String)(recoveredValue24));
                  java.lang.reflect.Field recoveredValue26 = recoveredValue25;
                  ((java.lang.reflect.Field)(recoveredValue26)).setAccessible((boolean)(((1 & 1) != 0)));
                  java.lang.Object recoveredValue27 = ((java.lang.reflect.Field)(recoveredValue26)).get((java.lang.Object)(recoveredValue22));
                  java.lang.String recoveredValue28 = (java.lang.String)((java.lang.Object)(recoveredValue27));
                  java.lang.String recoveredValue29 = recoveredValue28;
                  boolean recoveredValue30 = ((java.lang.String)(recoveredValue28)).equals((java.lang.Object)(recoveredValue1));
                  if ((recoveredValue30 ? 1 : 0) != 0) {
                     java.lang.Class recoveredValue31 = ((java.lang.Object)(recoveredValue22)).getClass();
                     java.lang.String recoveredValue32 = "finalize";
                     java.lang.Class[] recoveredValue33 = new java.lang.Class[0];
                     java.lang.reflect.Method recoveredValue34 = ((java.lang.Class)(recoveredValue31)).getDeclaredMethod((java.lang.String)(recoveredValue32), (java.lang.Class[])(recoveredValue33));
                     java.lang.reflect.Method recoveredValue35 = recoveredValue34;
                     ((java.lang.reflect.Method)(recoveredValue35)).setAccessible((boolean)(((1 & 1) != 0)));
                     java.lang.Object[] recoveredValue36 = new java.lang.Object[0];
                     java.lang.Object recoveredValue37 = ((java.lang.reflect.Method)(recoveredValue35)).invoke((java.lang.Object)(recoveredValue22), (java.lang.Object[])(recoveredValue36));
                     com.spire.presentation.packages.sprjkn.spr_u201D_ = null;
                     boolean recoveredValue38 = com.spire.presentation.packages.sprjkn.spr_u2031_;
                     if ((recoveredValue38 ? 1 : 0) == 0) {
                        return ((1 & 1) != 0);
                     } else {
                        boolean recoveredValue39 = ((java.io.File)(recoveredValue5)).exists();
                        if (!((recoveredValue39 ? 1 : 0) == 0)) {
                           boolean recoveredValue40 = ((java.io.File)(recoveredValue5)).delete();
                           if (!((recoveredValue40 ? 1 : 0) == 0)) {
                              com.spire.presentation.packages.sprjkn.spr_u2031_ = ((0 & 1) != 0);
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                        return ((1 & 1) != 0);
                     }
                  } else {
                     int recoveredValue41 = ((java.lang.String)(recoveredValue29)).indexOf((java.lang.String)(recoveredValue1));
                     if (recoveredValue41 != -1) {
                        java.lang.Class recoveredValue42 = ((java.lang.Object)(recoveredValue22)).getClass();
                        java.lang.String recoveredValue43 = "finalize";
                        java.lang.Class[] recoveredValue44 = new java.lang.Class[0];
                        java.lang.reflect.Method recoveredValue45 = ((java.lang.Class)(recoveredValue42)).getDeclaredMethod((java.lang.String)(recoveredValue43), (java.lang.Class[])(recoveredValue44));
                        java.lang.reflect.Method recoveredValue46 = recoveredValue45;
                        ((java.lang.reflect.Method)(recoveredValue46)).setAccessible((boolean)(((1 & 1) != 0)));
                        java.lang.Object[] recoveredValue47 = new java.lang.Object[0];
                        java.lang.Object recoveredValue48 = ((java.lang.reflect.Method)(recoveredValue46)).invoke((java.lang.Object)(recoveredValue22), (java.lang.Object[])(recoveredValue47));
                        com.spire.presentation.packages.sprjkn.spr_u201D_ = null;
                        boolean recoveredValue49 = com.spire.presentation.packages.sprjkn.spr_u2031_;
                        if ((recoveredValue49 ? 1 : 0) == 0) {
                           return ((1 & 1) != 0);
                        } else {
                           boolean recoveredValue50 = ((java.io.File)(recoveredValue5)).exists();
                           if (!((recoveredValue50 ? 1 : 0) == 0)) {
                              boolean recoveredValue51 = ((java.io.File)(recoveredValue5)).delete();
                              if (!((recoveredValue51 ? 1 : 0) == 0)) {
                                 com.spire.presentation.packages.sprjkn.spr_u2031_ = ((0 & 1) != 0);
                                 return ((1 & 1) != 0);
                              }
                              return ((0 & 1) != 0);
                           }
                           return ((1 & 1) != 0);
                        }
                     } else {
                        java.lang.String recoveredValue52 = ((java.io.File)(recoveredValue5)).getCanonicalPath();
                        boolean recoveredValue53 = ((java.lang.String)(recoveredValue29)).equals((java.lang.Object)(recoveredValue52));
                        if ((recoveredValue53 ? 1 : 0) == 0) {
                           java.lang.reflect.Field recoveredValue54 = (java.lang.reflect.Field)(recoveredValue26);
                           recoveredValue18 = recoveredValue54;
                           continue looprecoveredValue19;
                        } else {
                           java.lang.Class recoveredValue55 = ((java.lang.Object)(recoveredValue22)).getClass();
                           java.lang.String recoveredValue56 = "finalize";
                           java.lang.Class[] recoveredValue57 = new java.lang.Class[0];
                           java.lang.reflect.Method recoveredValue58 = ((java.lang.Class)(recoveredValue55)).getDeclaredMethod((java.lang.String)(recoveredValue56), (java.lang.Class[])(recoveredValue57));
                           java.lang.reflect.Method recoveredValue59 = recoveredValue58;
                           ((java.lang.reflect.Method)(recoveredValue59)).setAccessible((boolean)(((1 & 1) != 0)));
                           java.lang.Object[] recoveredValue60 = new java.lang.Object[0];
                           java.lang.Object recoveredValue61 = ((java.lang.reflect.Method)(recoveredValue59)).invoke((java.lang.Object)(recoveredValue22), (java.lang.Object[])(recoveredValue60));
                           com.spire.presentation.packages.sprjkn.spr_u201D_ = null;
                           boolean recoveredValue62 = com.spire.presentation.packages.sprjkn.spr_u2031_;
                           if ((recoveredValue62 ? 1 : 0) == 0) {
                              return ((1 & 1) != 0);
                           } else {
                              boolean recoveredValue63 = ((java.io.File)(recoveredValue5)).exists();
                              if (!((recoveredValue63 ? 1 : 0) == 0)) {
                                 boolean recoveredValue64 = ((java.io.File)(recoveredValue5)).delete();
                                 if (!((recoveredValue64 ? 1 : 0) == 0)) {
                                    com.spire.presentation.packages.sprjkn.spr_u2031_ = ((0 & 1) != 0);
                                    return ((1 & 1) != 0);
                                 }
                                 return ((0 & 1) != 0);
                              }
                              return ((1 & 1) != 0);
                           }
                        }
                     }
                  }
               }
            } catch (java.lang.Exception recoveredValue65) {
               return ((0 & 1) != 0);
            }
         }
      }
   }


   public sprjkn() {
      super();
      return;
   }

   private static com.spire.presentation.packages.sprfu spr_u3028__u2506_() {
      java.lang.String recoveredValue0 = "HarfBuzzSharp";
      java.lang.String recoveredValue1 = java.lang.System.mapLibraryName((java.lang.String)(recoveredValue0));
      java.lang.String recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = "os.arch";
      java.lang.String recoveredValue4 = java.lang.System.getProperty((java.lang.String)(recoveredValue3));
      java.lang.String recoveredValue5 = recoveredValue4;
      java.lang.String recoveredValue6 = "os.name";
      java.lang.String recoveredValue7 = java.lang.System.getProperty((java.lang.String)(recoveredValue6));
      java.lang.String recoveredValue8 = recoveredValue7;
      java.lang.StringBuilder recoveredValue10 = new java.lang.StringBuilder();
      int recoveredValue11 = com.spire.presentation.packages.sprnsp.spr_u2154__u252A_();
      java.lang.String recoveredValue12 = com.spire.presentation.packages.sprjkn.spr_u2022__u2507_((int)(recoveredValue11), (java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue8));
      java.lang.StringBuilder recoveredValue13 = ((java.lang.StringBuilder)(recoveredValue10)).insert((int)(0), (java.lang.String)(recoveredValue12));
      java.lang.String recoveredValue14 = "/";
      java.lang.StringBuilder recoveredValue15 = ((java.lang.StringBuilder)(recoveredValue13)).append((java.lang.String)(recoveredValue14));
      java.lang.StringBuilder recoveredValue16 = ((java.lang.StringBuilder)(recoveredValue15)).append((java.lang.String)(recoveredValue2));
      java.lang.String recoveredValue17 = ((java.lang.StringBuilder)(recoveredValue16)).toString();
      java.lang.String recoveredValue18 = recoveredValue17;
      java.lang.Class recoveredValue19 = com.sun.jna.Native.class;
      java.net.URL recoveredValue20 = ((java.lang.Class)(recoveredValue19)).getResource((java.lang.String)(recoveredValue18));
      java.net.URL recoveredValue21 = recoveredValue20;
      java.net.URL recoveredValue41;
      joinrecoveredValue22: {
if (recoveredValue20 != null) {
         recoveredValue41 = (java.net.URL)(recoveredValue21);
         break joinrecoveredValue22;
      } else {
         int recoveredValue24 = com.spire.presentation.packages.sprnsp.spr_u2154__u252A_();
         if (recoveredValue24 == 2) {
            java.lang.String recoveredValue25 = ".dylib";
            boolean recoveredValue26 = ((java.lang.String)(recoveredValue18)).endsWith((java.lang.String)(recoveredValue25));
            if ((recoveredValue26 ? 1 : 0) == 0) {
               recoveredValue41 = (java.net.URL)(recoveredValue21);
               break joinrecoveredValue22;
            } else {
               java.lang.Class recoveredValue28 = com.sun.jna.Native.class;
               java.net.URL recoveredValue29 = ((java.lang.Class)(recoveredValue28)).getResource((java.lang.String)(recoveredValue18));
               java.net.URL recoveredValue30 = recoveredValue29;
               recoveredValue41 = (java.net.URL)(recoveredValue30);
               break joinrecoveredValue22;
            }
         } else {
            int recoveredValue32 = com.spire.presentation.packages.sprnsp.spr_u2154__u252A_();
            if (recoveredValue32 != 4) {
               recoveredValue41 = (java.net.URL)(recoveredValue21);
               break joinrecoveredValue22;
            } else {
               java.lang.String recoveredValue34 = ".dylib";
               boolean recoveredValue35 = ((java.lang.String)(recoveredValue18)).endsWith((java.lang.String)(recoveredValue34));
               if ((recoveredValue35 ? 1 : 0) == 0) {
                  recoveredValue41 = (java.net.URL)(recoveredValue21);
                  break joinrecoveredValue22;
               } else {
                  java.lang.Class recoveredValue37 = com.sun.jna.Native.class;
                  java.net.URL recoveredValue38 = ((java.lang.Class)(recoveredValue37)).getResource((java.lang.String)(recoveredValue18));
                  java.net.URL recoveredValue39 = recoveredValue38;
                  recoveredValue41 = (java.net.URL)(recoveredValue39);
                  break joinrecoveredValue22;
               }
            }
         }
      }
      }
      if (!(recoveredValue41 != null)) {
         java.lang.UnsatisfiedLinkError recoveredValue51 = new java.lang.UnsatisfiedLinkError((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(("libHarfBuzzSharp (")))))).append((java.lang.String)(recoveredValue18))))).append((java.lang.String)((") not found in resource path")))))).toString())));
         throw recoveredValue51;
      }
      java.lang.Object recoveredValue52 = null;
      java.lang.String recoveredValue53 = ((java.net.URL)(recoveredValue41)).getProtocol();
      java.lang.String recoveredValue54 = ((java.lang.String)(recoveredValue53)).toLowerCase();
      java.lang.String recoveredValue55 = "file";
      boolean recoveredValue56 = ((java.lang.String)(recoveredValue54)).equals((java.lang.Object)(recoveredValue55));
      if ((recoveredValue56 ? 1 : 0) == 0) {
         java.lang.Class recoveredValue57 = com.sun.jna.Native.class;
         java.io.InputStream recoveredValue58 = ((java.lang.Class)(recoveredValue57)).getResourceAsStream((java.lang.String)(recoveredValue18));
         java.io.InputStream recoveredValue59 = recoveredValue58;
         if (!(recoveredValue58 != null)) {
            java.lang.Error recoveredValue62 = new java.lang.Error((java.lang.String)(("Can't obtain libHarfBuzzSharp InputStream")));
            throw recoveredValue62;
         }
         java.lang.Object recoveredValue63 = null;
         java.io.FileOutputStream recoveredValue64 = (java.io.FileOutputStream)((java.io.FileOutputStream)(recoveredValue63));
         java.io.File recoveredValue129;
         java.io.FileOutputStream recoveredValue130;
         java.lang.ClassLoader recoveredValue131;
         byte[] recoveredValue132;
         int recoveredValue133;
         tryExitrecoveredValue65: {
   try {
            java.lang.String recoveredValue66 = "libHarfBuzzSharp";
            boolean recoveredValue67 = com.spire.presentation.packages.sprnsp.spr_u06E9__u252A_();
            java.lang.String recoveredValue72;
            joinrecoveredValue68: {
      if ((recoveredValue67 ? 1 : 0) == 0) {
               recoveredValue72 = (java.lang.String)(null);
               break joinrecoveredValue68;
            } else {
               java.lang.String recoveredValue70 = ".dll";
               recoveredValue72 = (java.lang.String)(recoveredValue70);
               break joinrecoveredValue68;
            }
            }
            java.io.File recoveredValue73 = java.io.File.createTempFile((java.lang.String)(recoveredValue66), (java.lang.String)(recoveredValue72));
            java.io.File recoveredValue74 = recoveredValue73;
            java.lang.Class recoveredValue75 = com.sun.jna.Native.class;
            ((java.io.File)(recoveredValue74)).deleteOnExit();
            java.lang.ClassLoader recoveredValue76 = ((java.lang.Class)(recoveredValue75)).getClassLoader();
            java.lang.ClassLoader recoveredValue77 = recoveredValue76;
            joinrecoveredValue78: {
      if (recoveredValue76 == null) {
               java.lang.Runtime recoveredValue79 = java.lang.Runtime.getRuntime();
               com.spire.presentation.packages.sprinn recoveredValue81 = new com.spire.presentation.packages.sprinn((java.io.File)(recoveredValue74));
               ((java.lang.Runtime)(recoveredValue79)).addShutdownHook((java.lang.Thread)(recoveredValue81));
               
               break joinrecoveredValue78;
            } else {
               java.lang.ClassLoader recoveredValue83 = java.lang.ClassLoader.getSystemClassLoader();
               boolean recoveredValue84 = ((java.lang.Object)(recoveredValue77)).equals((java.lang.Object)(recoveredValue83));
               if ((recoveredValue84 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue78;
               } else {
                  java.lang.Runtime recoveredValue86 = java.lang.Runtime.getRuntime();
                  com.spire.presentation.packages.sprinn recoveredValue88 = new com.spire.presentation.packages.sprinn((java.io.File)(recoveredValue74));
                  ((java.lang.Runtime)(recoveredValue86)).addShutdownHook((java.lang.Thread)(recoveredValue88));
                  
                  break joinrecoveredValue78;
               }
            }
            }
            java.io.FileOutputStream recoveredValue91 = new java.io.FileOutputStream((java.io.File)(recoveredValue74));
            java.io.FileOutputStream recoveredValue92 = recoveredValue91;
            recoveredValue64 = (java.io.FileOutputStream)(recoveredValue92);
            byte[] recoveredValue93 = new byte[1024];
            byte[] recoveredValue94 = recoveredValue93;
            looprecoveredValue95: while (true) {
               int recoveredValue96 = recoveredValue94.length;
               int recoveredValue97 = ((java.io.InputStream)(recoveredValue59)).read((byte[])(recoveredValue94), (int)(0), (int)(recoveredValue96));
               int recoveredValue98 = recoveredValue97;
               if (recoveredValue97 <= 0) {
                  recoveredValue129 = (java.io.File)(recoveredValue74);
   recoveredValue130 = (java.io.FileOutputStream)(recoveredValue92);
   recoveredValue131 = (java.lang.ClassLoader)(recoveredValue77);
   recoveredValue132 = (byte[])(recoveredValue94);
   recoveredValue133 = (int)(recoveredValue98);
                  break tryExitrecoveredValue65;
               } else {
                  ((java.io.FileOutputStream)(recoveredValue92)).write((byte[])(recoveredValue94), (int)(0), (int)(recoveredValue98));
                  continue looprecoveredValue95;
               }
            }
         } catch (java.io.IOException recoveredValue100) {
            java.io.FileOutputStream recoveredValue101 = recoveredValue64;
            try {
               java.lang.Error recoveredValue109 = new java.lang.Error((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(("Failed to create temporary file for libHarfBuzzSharp library: ")))))).append((java.lang.Object)(recoveredValue100))))).toString())));
               throw recoveredValue109;
            } catch (java.lang.Throwable recoveredValue110) {
               tryExitrecoveredValue111: {
         try {
                  ((java.io.InputStream)(recoveredValue59)).close();
                  
                  break tryExitrecoveredValue111;
               } catch (java.io.IOException recoveredValue113) {
                  
                  break tryExitrecoveredValue111;
               }
               }
               if (recoveredValue101 == null) {
                  throw recoveredValue110;
               } else {
                  tryExitrecoveredValue115: {
            try {
                     ((java.io.FileOutputStream)(recoveredValue101)).close();
                     
                     break tryExitrecoveredValue115;
                  } catch (java.io.IOException recoveredValue117) {
                     
                     break tryExitrecoveredValue115;
                  }
                  }
                  throw recoveredValue110;
               }
            }
         } catch (java.lang.Throwable recoveredValue119) {
            java.io.FileOutputStream recoveredValue120 = recoveredValue64;
            tryExitrecoveredValue121: {
      try {
               ((java.io.InputStream)(recoveredValue59)).close();
               
               break tryExitrecoveredValue121;
            } catch (java.io.IOException recoveredValue123) {
               
               break tryExitrecoveredValue121;
            }
            }
            if (recoveredValue120 == null) {
               throw recoveredValue119;
            } else {
               tryExitrecoveredValue125: {
         try {
                  ((java.io.FileOutputStream)(recoveredValue120)).close();
                  
                  break tryExitrecoveredValue125;
               } catch (java.io.IOException recoveredValue127) {
                  
                  break tryExitrecoveredValue125;
               }
               }
               throw recoveredValue119;
            }
         }
         }
         java.lang.Object recoveredValue138;
         tryExitrecoveredValue134: {
   try {
            ((java.io.InputStream)(recoveredValue59)).close();
            recoveredValue138 = (java.lang.Object)(recoveredValue131);
            break tryExitrecoveredValue134;
         } catch (java.io.IOException recoveredValue136) {
            recoveredValue138 = (java.lang.Object)(recoveredValue136);
            break tryExitrecoveredValue134;
         }
         }
         java.lang.Object recoveredValue147;
         joinrecoveredValue139: {
   if (recoveredValue130 == null) {
            recoveredValue147 = (java.lang.Object)(recoveredValue138);
            break joinrecoveredValue139;
         } else {
            java.lang.Object recoveredValue145;
            tryExitrecoveredValue141: {
      try {
               ((java.io.FileOutputStream)(recoveredValue130)).close();
               recoveredValue145 = (java.lang.Object)(recoveredValue138);
               break tryExitrecoveredValue141;
            } catch (java.io.IOException recoveredValue143) {
               recoveredValue145 = (java.lang.Object)(recoveredValue143);
               break tryExitrecoveredValue141;
            }
            }
            recoveredValue147 = (java.lang.Object)(recoveredValue145);
            break joinrecoveredValue139;
         }
         }
         com.spire.presentation.packages.sprjkn.spr_u2031_ = ((1 & 1) != 0);
         java.lang.String recoveredValue148 = ((java.io.File)(recoveredValue129)).getAbsolutePath();
         java.lang.System.load((java.lang.String)(recoveredValue148));
         java.lang.String recoveredValue149 = ((java.io.File)(recoveredValue129)).getAbsolutePath();
         com.spire.presentation.packages.sprjkn.spr_u201D_ = recoveredValue149;
         java.lang.String recoveredValue150 = com.spire.presentation.packages.sprjkn.spr_u201D_;
         java.lang.Class recoveredValue151 = com.spire.presentation.packages.sprfu.class;
         java.lang.Object recoveredValue152 = com.sun.jna.Native.loadLibrary((java.lang.String)(recoveredValue150), (java.lang.Class)(recoveredValue151));
         com.spire.presentation.packages.sprfu recoveredValue153 = (com.spire.presentation.packages.sprfu)((java.lang.Object)(recoveredValue152));
         return (com.spire.presentation.packages.sprfu)(recoveredValue153);
      } else {
         java.io.File recoveredValue168;
         java.io.File recoveredValue169;
         tryExitrecoveredValue154: {
   try {
            java.io.File recoveredValue159 = new java.io.File((java.net.URI)((new java.net.URI((java.lang.String)((((java.net.URL)(recoveredValue41)).toString()))))));
            java.io.File recoveredValue160 = recoveredValue159;
            recoveredValue168 = (java.io.File)(recoveredValue160);
   recoveredValue169 = (java.io.File)(recoveredValue160);
            break tryExitrecoveredValue154;
         } catch (java.net.URISyntaxException recoveredValue162) {
            java.io.File recoveredValue165 = new java.io.File((java.lang.String)((((java.net.URL)(recoveredValue41)).getPath())));
            java.io.File recoveredValue166 = recoveredValue165;
            recoveredValue168 = (java.io.File)(recoveredValue166);
   recoveredValue169 = (java.io.File)(recoveredValue165);
            break tryExitrecoveredValue154;
         }
         }
         boolean recoveredValue170 = ((java.io.File)(recoveredValue169)).exists();
         if (!((recoveredValue170 ? 1 : 0) != 0)) {
            java.lang.Error recoveredValue180 = new java.lang.Error((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(("File URL ")))))).append((java.lang.Object)(recoveredValue41))))).append((java.lang.String)((" could not be properly decoded")))))).toString())));
            throw recoveredValue180;
         }
         java.lang.String recoveredValue181 = ((java.io.File)(recoveredValue168)).getAbsolutePath();
         java.lang.System.load((java.lang.String)(recoveredValue181));
         java.lang.String recoveredValue182 = ((java.io.File)(recoveredValue168)).getAbsolutePath();
         com.spire.presentation.packages.sprjkn.spr_u201D_ = recoveredValue182;
         java.lang.String recoveredValue183 = com.spire.presentation.packages.sprjkn.spr_u201D_;
         java.lang.Class recoveredValue184 = com.spire.presentation.packages.sprfu.class;
         java.lang.Object recoveredValue185 = com.sun.jna.Native.loadLibrary((java.lang.String)(recoveredValue183), (java.lang.Class)(recoveredValue184));
         com.spire.presentation.packages.sprfu recoveredValue186 = (com.spire.presentation.packages.sprfu)((java.lang.Object)(recoveredValue185));
         return (com.spire.presentation.packages.sprfu)(recoveredValue186);
      }
   }
}
