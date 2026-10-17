package com.spire.presentation.packages;

import com.sun.imageio.plugins.jpeg.JPEGImageReader;
import java.awt.image.BufferedImage;
import java.awt.image.DirectColorModel;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageReaderSpi;
import javax.imageio.stream.ImageInputStream;

public class sprlcea extends JPEGImageReader {
   private static final int[] spr_u2046_;
   private static final String spr_u2122_ = "rswop.icm";
   private static final int spr_u2021_ = 2;
   private static DirectColorModel spr_u2022_ = new DirectColorModel(24, 16711680, 65280, 255, 0);
   private static final int spr_u00AE_ = 3;
   private boolean spr_u00A9_;
   private static final int[] spr_u2019_;
   private boolean spr_u00B6_ = true;
   public ImageInputStream spr_u201C_ = null;
   private BufferedImage spr_u2018_;
   private static final int spr_u2020_ = 16;
   private static final int spr_u2026_ = 255;
   private static final int spr_u203C_ = 1;
   private static final int[] spr_u201D_;
   private static final int[] spr_u2031_;

   @Override
   public IIOMetadata getImageMetadata(int i) throws IOException {
      return this.spr_u00B6_ ? null : super.getImageMetadata(i);
   }

   static {
      int[] aint = new int[256];
      boolean flag = true;
      spr_u2046_ = aint;
      aint = new int[256];
      flag = true;
      spr_u201D_ = aint;
      aint = new int[256];
      flag = true;
      spr_u2019_ = aint;
      aint = new int[256];
      flag = true;
      spr_u2031_ = aint;
   }

   @Override
   public BufferedImage read(int i, ImageReadParam imagereadparam) throws IOException {
      if (this.spr_u00B6_) {
         this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
         return this.spr_u2528__u00AC__uFEFF__u2014_/* $VF was: spr┨¬﻿— */();
      } else {
         return super.read(i, imagereadparam);
      }
   }

   @Override
   public void setInput(Object object, boolean i, boolean j) {
      super.setInput(object, (boolean)i, (boolean)j);
      this.spr_u201C_ = (ImageInputStream)object;
   }

   @Override
   public int getNumImages(boolean i) throws IOException {
      return this.spr_u00B6_ ? 1 : super.getNumImages((boolean)i);
   }

   @Override
   public int getWidth(int i) throws IOException {
      return this.spr_u00B6_ ? this.spr_u2528__u00AC__uFEFF__u2014_/* $VF was: spr┨¬﻿— */().getWidth() : super.getWidth(i);
   }

   @Override
   public int getHeight(int i) throws IOException {
      return this.spr_u00B6_ ? this.spr_u2528__u00AC__uFEFF__u2014_/* $VF was: spr┨¬﻿— */().getHeight() : super.getHeight(i);
   }

   @Override
   public Iterator<ImageTypeSpecifier> getImageTypes(int i) throws IOException {
      if (this.spr_u00B6_) {
         this.spr_u2528__u00AC__uFEFF__u2014_/* $VF was: spr┨¬﻿— */();
         LinkedList linkedlist = new LinkedList();
         linkedlist.add(new ImageTypeSpecifier(spr_u2022_, spr_u2022_.createCompatibleSampleModel(this.spr_u2018_.getWidth(), this.spr_u2018_.getHeight())));
         return linkedlist.iterator();
      } else {
         return super.getImageTypes(i);
      }
   }

   public sprlcea(ImageReaderSpi imagereaderspi) {
      super(imagereaderspi);
      this.spr_u00A9_ = true;
   }

   @Override
   public void reset() {
      super.reset();
      this.spr_u00B6_ = true;
   }

   @Override
   public IIOMetadata getStreamMetadata() throws IOException {
      return this.spr_u00B6_ ? null : super.getStreamMetadata();
   }

   
       private /* synthetic */ void spr_u2515__u2521_(int arg0) {
           if (arg0 > 0) {
               throw new IndexOutOfBoundsException(sprccb.spr_u2156__u201C_((String)">h6b2L9a2}w;w5v"));
           }
       }

   private java.awt.image.BufferedImage spr_u2528__u00AC__uFEFF__u2014_() throws java.io.IOException {
      java.awt.image.BufferedImage recoveredValue0 = ((com.spire.presentation.packages.sprlcea)(this)).spr_u2018_;
      if (recoveredValue0 != null) {
         java.awt.image.BufferedImage recoveredValue1 = ((com.spire.presentation.packages.sprlcea)(this)).spr_u2018_;
         return (java.awt.image.BufferedImage)(recoveredValue1);
      } else {
         boolean recoveredValue2 = ((com.spire.presentation.packages.sprlcea)(this)).spr_u00A9_;
         java.awt.image.BufferedImage recoveredValue3 = this.spr_u00AC__u00A9__uFEFF__u2014_((boolean)(recoveredValue2));
         ((com.spire.presentation.packages.sprlcea)(this)).spr_u2018_ = recoveredValue3;
         java.awt.image.BufferedImage recoveredValue4 = ((com.spire.presentation.packages.sprlcea)(this)).spr_u2018_;
         return (java.awt.image.BufferedImage)(recoveredValue4);
      }
   }

   private java.awt.color.ICC_Profile spr_u2590__u00AC__uFEFF__u2014_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      if (!(recoveredValue0 <= 0)) {
         try {
            java.io.ByteArrayInputStream recoveredValue2 = new java.io.ByteArrayInputStream((byte[])(arg0));
            java.awt.color.ICC_Profile recoveredValue3 = java.awt.color.ICC_Profile.getInstance((java.io.InputStream)(recoveredValue2));
            return (java.awt.color.ICC_Profile)(recoveredValue3);
         } catch (java.lang.Exception recoveredValue4) {
            com.spire.presentation.packages.spramja.spr_u2522__u2440__uFEFF__u2014_((java.lang.Throwable)(recoveredValue4));
            return (java.awt.color.ICC_Profile)(null);
         }
      }
      return (java.awt.color.ICC_Profile)(null);
   }

   private java.awt.image.BufferedImage spr_u21A1__u00A9__uFEFF__u2014_(boolean arg0, int arg1) throws java.io.IOException {
      int recoveredValue0 = 1;
      java.lang.Object recoveredValue1 = null;
      java.lang.Object recoveredValue2 = null;
      try {
         java.awt.image.BufferedImage recoveredValue3 = super.read((int)(0), (javax.imageio.ImageReadParam)(null));
         java.awt.image.BufferedImage recoveredValue4 = recoveredValue3;
         return (java.awt.image.BufferedImage)(recoveredValue4);
      } catch (javax.imageio.IIOException recoveredValue5) {
         int recoveredValue6 = 2;
         int recoveredValue11;
         joinrecoveredValue7: {
   if (arg1 != 2) {
            recoveredValue11 = (int)(recoveredValue6);
            break joinrecoveredValue7;
         } else {
            int recoveredValue9 = 3;
            recoveredValue11 = (int)(recoveredValue9);
            break joinrecoveredValue7;
         }
         }
         java.lang.Object recoveredValue12 = null;
         java.awt.image.Raster recoveredValue13 = super.readRaster((int)(0), (javax.imageio.ImageReadParam)(null));
         java.awt.image.WritableRaster recoveredValue14 = (java.awt.image.WritableRaster)((java.lang.Object)(recoveredValue13));
         java.awt.image.WritableRaster recoveredValue15 = recoveredValue14;
         joinrecoveredValue16: {
   if (recoveredValue11 != 3) {
            
            break joinrecoveredValue16;
         } else {
            com.spire.presentation.packages.sprlcea.spr_u2247__u00A9__uFEFF__u2014_((java.awt.image.WritableRaster)(recoveredValue15));
            
            break joinrecoveredValue16;
         }
         }
         joinrecoveredValue19: {
   if ((arg0 ? 1 : 0) == 0) {
            
            break joinrecoveredValue19;
         } else {
            com.spire.presentation.packages.sprlcea.spr_u2504__u00A9__uFEFF__u2014_((java.awt.image.WritableRaster)(recoveredValue15));
            
            break joinrecoveredValue19;
         }
         }
         java.awt.image.BufferedImage recoveredValue22 = com.spire.presentation.packages.sprlcea.spr_u2109__u00AC__uFEFF__u2014_((java.awt.image.Raster)(recoveredValue15), (java.awt.color.ICC_Profile)((java.awt.color.ICC_Profile)(recoveredValue12)));
         java.awt.image.BufferedImage recoveredValue23 = recoveredValue22;
         return (java.awt.image.BufferedImage)(recoveredValue22);
      }
   }

   private java.awt.image.BufferedImage spr_u00AC__u00A9__uFEFF__u2014_(boolean arg0) throws java.io.IOException {
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      java.util.Hashtable recoveredValue2 = recoveredValue1;
      javax.imageio.stream.ImageInputStream recoveredValue3 = ((com.spire.presentation.packages.sprlcea)(this)).spr_u201C_;
      ((javax.imageio.stream.ImageInputStream)(recoveredValue3)).seek((long)(0L));
      int recoveredValue4 = 0;
      int recoveredValue5 = 0;
      int recoveredValue6 = 0;
      int recoveredValue7 = 0;
      java.io.ByteArrayOutputStream recoveredValue9 = new java.io.ByteArrayOutputStream();
      java.io.ByteArrayOutputStream recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprriea recoveredValue15 = new com.spire.presentation.packages.sprriea((java.io.InputStream)((new com.spire.presentation.packages.sprliea((javax.imageio.stream.ImageInputStream)((((com.spire.presentation.packages.sprlcea)(this)).spr_u201C_))))));
      com.spire.presentation.packages.sprriea recoveredValue16 = recoveredValue15;
      com.spire.presentation.packages.sprrgea recoveredValue17 = ((com.spire.presentation.packages.sprriea)(recoveredValue15)).spr_u244A__u00A9__uFEFF__u2014_();
      com.spire.presentation.packages.sprrgea recoveredValue18 = recoveredValue17;
      int recoveredValue19 = (int)(recoveredValue4);
      int recoveredValue20 = (int)(recoveredValue5);
      int recoveredValue21 = (int)(recoveredValue6);
      int recoveredValue22 = (int)(recoveredValue7);
      com.spire.presentation.packages.sprrgea recoveredValue23 = (com.spire.presentation.packages.sprrgea)(recoveredValue18);
      com.spire.presentation.packages.sprrgea recoveredValue24 = (com.spire.presentation.packages.sprrgea)(recoveredValue17);
      looprecoveredValue25: while (true) {
         int recoveredValue379;
         joinrecoveredValue26: {
   if (recoveredValue24 == null) {
            recoveredValue379 = (int)(recoveredValue19);
            break joinrecoveredValue26;
         } else {
            int recoveredValue28 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u201D_;
            joinrecoveredValue29: {
      if (65472 > recoveredValue28) {
               
               break joinrecoveredValue29;
            } else {
               int recoveredValue31 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u201D_;
               if (recoveredValue31 <= 65475) {
                  java.io.DataInputStream recoveredValue33 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue16));
                  java.io.DataInputStream recoveredValue34 = recoveredValue33;
                  int recoveredValue35 = ((java.io.DataInputStream)(recoveredValue34)).readUnsignedByte();
                  int recoveredValue36 = recoveredValue35;
                  int recoveredValue37 = ((java.io.DataInputStream)(recoveredValue34)).readUnsignedShort();
                  int recoveredValue38 = recoveredValue37;
                  int recoveredValue39 = ((java.io.DataInputStream)(recoveredValue34)).readUnsignedShort();
                  int recoveredValue40 = recoveredValue39;
                  int recoveredValue41 = ((java.io.DataInputStream)(recoveredValue34)).readUnsignedByte();
                  int recoveredValue42 = recoveredValue41;
                  recoveredValue379 = (int)(recoveredValue42);
                  break joinrecoveredValue26;
               } else {
                  
                  break joinrecoveredValue29;
               }
            }
            }
            int recoveredValue45 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u201D_;
            joinrecoveredValue46: {
      if (65477 > recoveredValue45) {
               
               break joinrecoveredValue46;
            } else {
               int recoveredValue48 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u201D_;
               if (recoveredValue48 <= 65479) {
                  java.io.DataInputStream recoveredValue50 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue16));
                  java.io.DataInputStream recoveredValue51 = recoveredValue50;
                  int recoveredValue52 = ((java.io.DataInputStream)(recoveredValue51)).readUnsignedByte();
                  int recoveredValue53 = recoveredValue52;
                  int recoveredValue54 = ((java.io.DataInputStream)(recoveredValue51)).readUnsignedShort();
                  int recoveredValue55 = recoveredValue54;
                  int recoveredValue56 = ((java.io.DataInputStream)(recoveredValue51)).readUnsignedShort();
                  int recoveredValue57 = recoveredValue56;
                  int recoveredValue58 = ((java.io.DataInputStream)(recoveredValue51)).readUnsignedByte();
                  int recoveredValue59 = recoveredValue58;
                  recoveredValue379 = (int)(recoveredValue59);
                  break joinrecoveredValue26;
               } else {
                  
                  break joinrecoveredValue46;
               }
            }
            }
            int recoveredValue62 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u201D_;
            joinrecoveredValue63: {
      if (65481 > recoveredValue62) {
               
               break joinrecoveredValue63;
            } else {
               int recoveredValue65 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u201D_;
               if (recoveredValue65 <= 65483) {
                  java.io.DataInputStream recoveredValue67 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue16));
                  java.io.DataInputStream recoveredValue68 = recoveredValue67;
                  int recoveredValue69 = ((java.io.DataInputStream)(recoveredValue68)).readUnsignedByte();
                  int recoveredValue70 = recoveredValue69;
                  int recoveredValue71 = ((java.io.DataInputStream)(recoveredValue68)).readUnsignedShort();
                  int recoveredValue72 = recoveredValue71;
                  int recoveredValue73 = ((java.io.DataInputStream)(recoveredValue68)).readUnsignedShort();
                  int recoveredValue74 = recoveredValue73;
                  int recoveredValue75 = ((java.io.DataInputStream)(recoveredValue68)).readUnsignedByte();
                  int recoveredValue76 = recoveredValue75;
                  recoveredValue379 = (int)(recoveredValue76);
                  break joinrecoveredValue26;
               } else {
                  
                  break joinrecoveredValue63;
               }
            }
            }
            int recoveredValue79 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u201D_;
            joinrecoveredValue80: {
      if (65485 > recoveredValue79) {
               
               break joinrecoveredValue80;
            } else {
               int recoveredValue82 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u201D_;
               if (recoveredValue82 > 65487) {
                  
                  break joinrecoveredValue80;
               } else {
                  java.io.DataInputStream recoveredValue85 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue16));
                  java.io.DataInputStream recoveredValue86 = recoveredValue85;
                  int recoveredValue87 = ((java.io.DataInputStream)(recoveredValue86)).readUnsignedByte();
                  int recoveredValue88 = recoveredValue87;
                  int recoveredValue89 = ((java.io.DataInputStream)(recoveredValue86)).readUnsignedShort();
                  int recoveredValue90 = recoveredValue89;
                  int recoveredValue91 = ((java.io.DataInputStream)(recoveredValue86)).readUnsignedShort();
                  int recoveredValue92 = recoveredValue91;
                  int recoveredValue93 = ((java.io.DataInputStream)(recoveredValue86)).readUnsignedByte();
                  int recoveredValue94 = recoveredValue93;
                  recoveredValue379 = (int)(recoveredValue94);
                  break joinrecoveredValue26;
               }
            }
            }
            int recoveredValue96 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u201D_;
            if (recoveredValue96 != 65506) {
               int recoveredValue97 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u201D_;
               int recoveredValue317;
               int recoveredValue318;
               int recoveredValue319;
               joinrecoveredValue98: {
         if (recoveredValue97 != 65518) {
                  int recoveredValue99 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u201D_;
                  int recoveredValue285;
                  joinrecoveredValue100: {
            if (recoveredValue99 != 65504) {
                     int recoveredValue101 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u201D_;
                     int recoveredValue198;
                     joinrecoveredValue102: {
               if (recoveredValue101 != 65505) {
                        recoveredValue198 = (int)(recoveredValue22);
                        break joinrecoveredValue102;
                     } else {
                        int recoveredValue104 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u2031_;
                        int recoveredValue196;
                        joinrecoveredValue105: {
                  if (recoveredValue104 <= 0) {
                           recoveredValue196 = (int)(recoveredValue22);
                           break joinrecoveredValue105;
                        } else {
                           long recoveredValue107 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u203C_;
                           long recoveredValue108 = recoveredValue107;
                           java.io.DataInputStream recoveredValue110 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue16));
                           java.io.DataInputStream recoveredValue111 = recoveredValue110;
                           byte[] recoveredValue112 = new byte[4];
                           recoveredValue112[0] = (byte)(69);
                           recoveredValue112[1] = (byte)(120);
                           recoveredValue112[2] = (byte)(105);
                           recoveredValue112[3] = (byte)(102);
                           byte[] recoveredValue113 = recoveredValue112;
                           byte recoveredValue114 = ((java.io.DataInputStream)(recoveredValue111)).readByte();
                           byte recoveredValue115 = recoveredValue114;
                           byte recoveredValue116 = ((java.io.DataInputStream)(recoveredValue111)).readByte();
                           byte recoveredValue117 = recoveredValue116;
                           byte recoveredValue118 = ((java.io.DataInputStream)(recoveredValue111)).readByte();
                           byte recoveredValue119 = recoveredValue118;
                           byte recoveredValue120 = ((java.io.DataInputStream)(recoveredValue111)).readByte();
                           byte recoveredValue121 = recoveredValue120;
                           byte recoveredValue122 = recoveredValue113[0];
                           int recoveredValue194;
                           joinrecoveredValue123: {
                     if (recoveredValue115 != recoveredValue122) {
                              recoveredValue194 = (int)(recoveredValue22);
                              break joinrecoveredValue123;
                           } else {
                              byte recoveredValue125 = recoveredValue113[1];
                              int recoveredValue192;
                              joinrecoveredValue126: {
                        if (recoveredValue117 != recoveredValue125) {
                                 recoveredValue192 = (int)(recoveredValue22);
                                 break joinrecoveredValue126;
                              } else {
                                 byte recoveredValue128 = recoveredValue113[2];
                                 int recoveredValue190;
                                 joinrecoveredValue129: {
                           if (recoveredValue119 != recoveredValue128) {
                                    recoveredValue190 = (int)(recoveredValue22);
                                    break joinrecoveredValue129;
                                 } else {
                                    byte recoveredValue131 = recoveredValue113[3];
                                    int recoveredValue188;
                                    joinrecoveredValue132: {
                              if (recoveredValue121 != recoveredValue131) {
                                       recoveredValue188 = (int)(recoveredValue22);
                                       break joinrecoveredValue132;
                                    } else {
                                       int recoveredValue134 = ((java.io.DataInputStream)(recoveredValue111)).skipBytes((int)(2));
                                       long recoveredValue135 = (recoveredValue108 + 6L);
                                       long recoveredValue136 = recoveredValue135;
                                       int recoveredValue137 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u2031_;
                                       byte[] recoveredValue138 = new byte[recoveredValue137];
                                       byte[] recoveredValue139 = recoveredValue138;
                                       int recoveredValue140 = ((java.io.DataInputStream)(recoveredValue111)).read((byte[])(recoveredValue139));
                                       int recoveredValue181;
                                       com.spire.presentation.packages.sprpdja recoveredValue182;
                                       com.spire.presentation.packages.sprkgea recoveredValue183;
                                       java.awt.image.BufferedImage recoveredValue184;
                                       int recoveredValue185;
                                       tryExitrecoveredValue141: {
                                 tryExitrecoveredValue142: {
                                 try {
                                          com.spire.presentation.packages.sprpdja recoveredValue144 = new com.spire.presentation.packages.sprpdja((byte[])(recoveredValue139));
                                          com.spire.presentation.packages.sprpdja recoveredValue145 = recoveredValue144;
                                          com.spire.presentation.packages.sprkgea recoveredValue146 = com.spire.presentation.packages.sprkgea.spr_u2538__u2120_();
                                          com.spire.presentation.packages.sprkgea recoveredValue147 = recoveredValue146;
                                          ((com.spire.presentation.packages.sprkgea)(recoveredValue147)).setInput((java.lang.Object)(recoveredValue145));
                                          int recoveredValue148 = 1;
                                          java.awt.image.BufferedImage recoveredValue149 = ((com.spire.presentation.packages.sprkgea)(recoveredValue147)).read((int)(0));
                                          java.awt.image.BufferedImage recoveredValue150 = recoveredValue149;
                                          if (recoveredValue149 == null) {
                                             recoveredValue185 = (int)(recoveredValue148);
                                             break tryExitrecoveredValue142;
                                          } else {
                                             java.lang.String recoveredValue152 = "a'l\u000f";
                                             java.lang.String recoveredValue153 = com.spire.presentation.packages.sprccb.spr_u2156__u201C_((java.lang.String)(recoveredValue152));
                                             java.lang.Object recoveredValue154 = ((java.awt.image.BufferedImage)(recoveredValue150)).getProperty((java.lang.String)(recoveredValue153));
                                             java.lang.Object recoveredValue155 = java.awt.Image.UndefinedProperty;
                                             boolean recoveredValue156 = ((java.lang.Object)(recoveredValue154)).equals((java.lang.Object)(recoveredValue155));
                                             joinrecoveredValue157: {
                                       if ((recoveredValue156 ? 1 : 0) != 0) {
                                                
                                                break joinrecoveredValue157;
                                             } else {
                                                java.lang.String recoveredValue159 = "?i2A";
                                                java.lang.String recoveredValue160 = com.spire.presentation.packages.sprjpm.spr_u2156__u201C_((java.lang.String)(recoveredValue159));
                                                java.lang.String recoveredValue161 = "a'l\u000f";
                                                java.lang.String recoveredValue162 = com.spire.presentation.packages.sprccb.spr_u2156__u201C_((java.lang.String)(recoveredValue161));
                                                java.lang.Object recoveredValue163 = ((java.awt.image.BufferedImage)(recoveredValue150)).getProperty((java.lang.String)(recoveredValue162));
                                                java.lang.Object recoveredValue164 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue160), (java.lang.Object)(recoveredValue163));
                                                
                                                break joinrecoveredValue157;
                                             }
                                             }
                                             java.lang.String recoveredValue166 = "?i2@";
                                             java.lang.String recoveredValue167 = com.spire.presentation.packages.sprjpm.spr_u2156__u201C_((java.lang.String)(recoveredValue166));
                                             java.lang.Object recoveredValue168 = ((java.awt.image.BufferedImage)(recoveredValue150)).getProperty((java.lang.String)(recoveredValue167));
                                             java.lang.Object recoveredValue169 = java.awt.Image.UndefinedProperty;
                                             boolean recoveredValue170 = ((java.lang.Object)(recoveredValue168)).equals((java.lang.Object)(recoveredValue169));
                                             if ((recoveredValue170 ? 1 : 0) != 0) {
                                                recoveredValue185 = (int)(recoveredValue148);
                                                break tryExitrecoveredValue142;
                                             } else {
                                                java.lang.String recoveredValue172 = "a'l\u000e";
                                                java.lang.String recoveredValue173 = com.spire.presentation.packages.sprccb.spr_u2156__u201C_((java.lang.String)(recoveredValue172));
                                                java.lang.String recoveredValue174 = "?i2@";
                                                java.lang.String recoveredValue175 = com.spire.presentation.packages.sprjpm.spr_u2156__u201C_((java.lang.String)(recoveredValue174));
                                                java.lang.Object recoveredValue176 = ((java.awt.image.BufferedImage)(recoveredValue150)).getProperty((java.lang.String)(recoveredValue175));
                                                java.lang.Object recoveredValue177 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue173), (java.lang.Object)(recoveredValue176));
                                                recoveredValue181 = (int)(recoveredValue148);
                                 recoveredValue182 = (com.spire.presentation.packages.sprpdja)(recoveredValue145);
                                 recoveredValue183 = (com.spire.presentation.packages.sprkgea)(recoveredValue147);
                                 recoveredValue184 = (java.awt.image.BufferedImage)(recoveredValue150);
                                                break tryExitrecoveredValue141;
                                             }
                                          }
                                       } catch (java.lang.RuntimeException recoveredValue179) {
                                          recoveredValue185 = (int)(recoveredValue22);
                                          break tryExitrecoveredValue142;
                                       }
                                       }
                                       recoveredValue188 = (int)(recoveredValue185);
                                       break joinrecoveredValue132;
                                 
                                       }
                                       recoveredValue188 = (int)(recoveredValue181);
                                       break joinrecoveredValue132;
                                    }
                                    }
                                    recoveredValue190 = (int)(recoveredValue188);
                                    break joinrecoveredValue129;
                                 }
                                 }
                                 recoveredValue192 = (int)(recoveredValue190);
                                 break joinrecoveredValue126;
                              }
                              }
                              recoveredValue194 = (int)(recoveredValue192);
                              break joinrecoveredValue123;
                           }
                           }
                           recoveredValue196 = (int)(recoveredValue194);
                           break joinrecoveredValue105;
                        }
                        }
                        recoveredValue198 = (int)(recoveredValue196);
                        break joinrecoveredValue102;
                     }
                     }
                     recoveredValue285 = (int)(recoveredValue198);
                     break joinrecoveredValue100;
                  } else {
                     int recoveredValue200 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u2031_;
                     if (recoveredValue200 == 14) {
                        java.io.DataInputStream recoveredValue202 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue16));
                        java.io.DataInputStream recoveredValue203 = recoveredValue202;
                        byte[] recoveredValue204 = new byte[5];
                        recoveredValue204[0] = (byte)(74);
                        recoveredValue204[1] = (byte)(70);
                        recoveredValue204[2] = (byte)(73);
                        recoveredValue204[3] = (byte)(70);
                        recoveredValue204[4] = (byte)(0);
                        byte[] recoveredValue205 = recoveredValue204;
                        byte recoveredValue206 = ((java.io.DataInputStream)(recoveredValue203)).readByte();
                        byte recoveredValue207 = recoveredValue206;
                        byte recoveredValue208 = ((java.io.DataInputStream)(recoveredValue203)).readByte();
                        byte recoveredValue209 = recoveredValue208;
                        byte recoveredValue210 = ((java.io.DataInputStream)(recoveredValue203)).readByte();
                        byte recoveredValue211 = recoveredValue210;
                        byte recoveredValue212 = ((java.io.DataInputStream)(recoveredValue203)).readByte();
                        byte recoveredValue213 = recoveredValue212;
                        byte recoveredValue214 = ((java.io.DataInputStream)(recoveredValue203)).readByte();
                        byte recoveredValue215 = recoveredValue214;
                        byte recoveredValue216 = recoveredValue205[0];
                        joinrecoveredValue217: {
                  if (recoveredValue207 != recoveredValue216) {
                           
                           break joinrecoveredValue217;
                        } else {
                           byte recoveredValue219 = recoveredValue205[1];
                           joinrecoveredValue220: {
                     if (recoveredValue209 != recoveredValue219) {
                              
                              break joinrecoveredValue220;
                           } else {
                              byte recoveredValue222 = recoveredValue205[2];
                              joinrecoveredValue223: {
                        if (recoveredValue211 != recoveredValue222) {
                                 
                                 break joinrecoveredValue223;
                              } else {
                                 byte recoveredValue225 = recoveredValue205[3];
                                 joinrecoveredValue226: {
                           if (recoveredValue213 != recoveredValue225) {
                                    
                                    break joinrecoveredValue226;
                                 } else {
                                    byte recoveredValue228 = recoveredValue205[4];
                                    joinrecoveredValue229: {
                              if (recoveredValue215 != recoveredValue228) {
                                       
                                       break joinrecoveredValue229;
                                    } else {
                                       short recoveredValue231 = ((java.io.DataInputStream)(recoveredValue203)).readShort();
                                       byte recoveredValue232 = ((java.io.DataInputStream)(recoveredValue203)).readByte();
                                       byte recoveredValue233 = recoveredValue232;
                                       short recoveredValue234 = ((java.io.DataInputStream)(recoveredValue203)).readShort();
                                       short recoveredValue235 = recoveredValue234;
                                       short recoveredValue236 = ((java.io.DataInputStream)(recoveredValue203)).readShort();
                                       short recoveredValue237 = recoveredValue236;
                                       joinrecoveredValue238: {
                                 if (recoveredValue233 != 1) {
                                          joinrecoveredValue239: {
                                    if (recoveredValue233 != 2) {
                                             
                                             break joinrecoveredValue239;
                                          } else {
                                             float recoveredValue241 = (float)(recoveredValue235);
                                             float recoveredValue242 = (recoveredValue241 * 2.5399999618530273F);
                                             int recoveredValue243 = (int)(recoveredValue242);
                                             int recoveredValue244 = recoveredValue243;
                                             float recoveredValue245 = (float)(recoveredValue237);
                                             float recoveredValue246 = (recoveredValue245 * 2.5399999618530273F);
                                             int recoveredValue247 = (int)(recoveredValue246);
                                             int recoveredValue248 = recoveredValue247;
                                             java.lang.String recoveredValue249 = "a'l\u000f";
                                             java.lang.String recoveredValue250 = com.spire.presentation.packages.sprccb.spr_u2156__u201C_((java.lang.String)(recoveredValue249));
                                             float recoveredValue251 = (float)(recoveredValue244);
                                             java.lang.Float recoveredValue252 = java.lang.Float.valueOf((float)(recoveredValue251));
                                             float recoveredValue253 = ((java.lang.Float)(recoveredValue252)).floatValue();
                                             java.lang.Float recoveredValue254 = java.lang.Float.valueOf((float)(recoveredValue253));
                                             java.lang.Object recoveredValue255 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue250), (java.lang.Object)(recoveredValue254));
                                             java.lang.String recoveredValue256 = "?i2@";
                                             java.lang.String recoveredValue257 = com.spire.presentation.packages.sprjpm.spr_u2156__u201C_((java.lang.String)(recoveredValue256));
                                             float recoveredValue258 = (float)(recoveredValue248);
                                             java.lang.Float recoveredValue259 = java.lang.Float.valueOf((float)(recoveredValue258));
                                             float recoveredValue260 = ((java.lang.Float)(recoveredValue259)).floatValue();
                                             java.lang.Float recoveredValue261 = java.lang.Float.valueOf((float)(recoveredValue260));
                                             java.lang.Object recoveredValue262 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue257), (java.lang.Object)(recoveredValue261));
                                             
                                             break joinrecoveredValue239;
                                          }
                                          }
                                          
                                          break joinrecoveredValue238;
                                       } else {
                                          java.lang.String recoveredValue265 = "a'l\u000f";
                                          java.lang.String recoveredValue266 = com.spire.presentation.packages.sprccb.spr_u2156__u201C_((java.lang.String)(recoveredValue265));
                                          java.lang.Integer recoveredValue267 = java.lang.Integer.valueOf((int)(recoveredValue235));
                                          float recoveredValue268 = ((java.lang.Integer)(recoveredValue267)).floatValue();
                                          java.lang.Float recoveredValue269 = java.lang.Float.valueOf((float)(recoveredValue268));
                                          java.lang.Object recoveredValue270 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue266), (java.lang.Object)(recoveredValue269));
                                          java.lang.String recoveredValue271 = "?i2@";
                                          java.lang.String recoveredValue272 = com.spire.presentation.packages.sprjpm.spr_u2156__u201C_((java.lang.String)(recoveredValue271));
                                          java.lang.Integer recoveredValue273 = java.lang.Integer.valueOf((int)(recoveredValue237));
                                          float recoveredValue274 = ((java.lang.Integer)(recoveredValue273)).floatValue();
                                          java.lang.Float recoveredValue275 = java.lang.Float.valueOf((float)(recoveredValue274));
                                          java.lang.Object recoveredValue276 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue272), (java.lang.Object)(recoveredValue275));
                                          
                                          break joinrecoveredValue238;
                                       }
                                       }
                                       
                                       break joinrecoveredValue229;
                                    }
                                    }
                                    
                                    break joinrecoveredValue226;
                                 }
                                 }
                                 
                                 break joinrecoveredValue223;
                              }
                              }
                              
                              break joinrecoveredValue220;
                           }
                           }
                           
                           break joinrecoveredValue217;
                        }
                        }
                        recoveredValue285 = (int)(recoveredValue22);
                        break joinrecoveredValue100;
                     } else {
                        recoveredValue317 = (int)(recoveredValue20);
         recoveredValue318 = (int)(recoveredValue21);
         recoveredValue319 = (int)(recoveredValue22);
                        break joinrecoveredValue98;
                     }
                  }
                  }
                  recoveredValue317 = (int)(recoveredValue20);
         recoveredValue318 = (int)(recoveredValue21);
         recoveredValue319 = (int)(recoveredValue285);
                  break joinrecoveredValue98;
               } else {
                  int recoveredValue287 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u2031_;
                  int recoveredValue314;
                  int recoveredValue315;
                  joinrecoveredValue288: {
            if (recoveredValue287 != 12) {
                     recoveredValue314 = (int)(recoveredValue20);
            recoveredValue315 = (int)(recoveredValue21);
                     break joinrecoveredValue288;
                  } else {
                     java.io.DataInputStream recoveredValue291 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue16));
                     java.io.DataInputStream recoveredValue292 = recoveredValue291;
                     int recoveredValue293 = ((java.io.DataInputStream)(recoveredValue291)).readInt();
                     long recoveredValue294 = (long)(recoveredValue293);
                     int recoveredValue295 = (recoveredValue294 > 1097101154L ? 1 : recoveredValue294 == 1097101154L ? 0 : -1);
                     int recoveredValue311;
                     int recoveredValue312;
                     joinrecoveredValue296: {
               if (recoveredValue295 != 0) {
                        recoveredValue311 = (int)(recoveredValue20);
               recoveredValue312 = (int)(recoveredValue21);
                        break joinrecoveredValue296;
                     } else {
                        int recoveredValue298 = ((java.io.DataInputStream)(recoveredValue292)).readUnsignedShort();
                        int recoveredValue308;
                        int recoveredValue309;
                        joinrecoveredValue299: {
                  if (recoveredValue298 != 25856) {
                           recoveredValue308 = (int)(recoveredValue20);
                  recoveredValue309 = (int)(recoveredValue21);
                           break joinrecoveredValue299;
                        } else {
                           int recoveredValue301 = ((java.io.DataInputStream)(recoveredValue292)).readUnsignedByte();
                           int recoveredValue302 = ((java.io.DataInputStream)(recoveredValue292)).readUnsignedShort();
                           int recoveredValue303 = ((java.io.DataInputStream)(recoveredValue292)).readUnsignedShort();
                           int recoveredValue304 = ((java.io.DataInputStream)(recoveredValue292)).readUnsignedByte();
                           int recoveredValue305 = recoveredValue304;
                           int recoveredValue306 = 1;
                           recoveredValue308 = (int)(recoveredValue305);
                  recoveredValue309 = (int)(recoveredValue306);
                           break joinrecoveredValue299;
                        }
                        }
                        recoveredValue311 = (int)(recoveredValue308);
               recoveredValue312 = (int)(recoveredValue309);
                        break joinrecoveredValue296;
                     }
                     }
                     recoveredValue314 = (int)(recoveredValue311);
            recoveredValue315 = (int)(recoveredValue312);
                     break joinrecoveredValue288;
                  }
                  }
                  recoveredValue317 = (int)(recoveredValue314);
         recoveredValue318 = (int)(recoveredValue315);
         recoveredValue319 = (int)(recoveredValue22);
                  break joinrecoveredValue98;
               }
               }
               com.spire.presentation.packages.sprrgea recoveredValue320 = ((com.spire.presentation.packages.sprriea)(recoveredValue16)).spr_u244A__u00A9__uFEFF__u2014_();
               com.spire.presentation.packages.sprrgea recoveredValue321 = recoveredValue320;
               int recoveredValue322 = (int)(recoveredValue19);
               int recoveredValue323 = (int)(recoveredValue317);
               int recoveredValue324 = (int)(recoveredValue318);
               int recoveredValue325 = (int)(recoveredValue319);
               com.spire.presentation.packages.sprrgea recoveredValue326 = (com.spire.presentation.packages.sprrgea)(recoveredValue321);
               com.spire.presentation.packages.sprrgea recoveredValue327 = (com.spire.presentation.packages.sprrgea)(recoveredValue320);
               recoveredValue19 = recoveredValue322;
               recoveredValue20 = recoveredValue323;
               recoveredValue21 = recoveredValue324;
               recoveredValue22 = recoveredValue325;
               recoveredValue23 = recoveredValue326;
               recoveredValue24 = recoveredValue327;
               continue looprecoveredValue25;
            } else {
               int recoveredValue328 = ((com.spire.presentation.packages.sprrgea)(recoveredValue23)).spr_u2031_;
               if (recoveredValue328 < 26) {
                  com.spire.presentation.packages.sprrgea recoveredValue329 = ((com.spire.presentation.packages.sprriea)(recoveredValue16)).spr_u244A__u00A9__uFEFF__u2014_();
                  com.spire.presentation.packages.sprrgea recoveredValue330 = recoveredValue329;
                  int recoveredValue331 = (int)(recoveredValue19);
                  int recoveredValue332 = (int)(recoveredValue20);
                  int recoveredValue333 = (int)(recoveredValue21);
                  int recoveredValue334 = (int)(recoveredValue22);
                  com.spire.presentation.packages.sprrgea recoveredValue335 = (com.spire.presentation.packages.sprrgea)(recoveredValue330);
                  com.spire.presentation.packages.sprrgea recoveredValue336 = (com.spire.presentation.packages.sprrgea)(recoveredValue329);
                  recoveredValue19 = recoveredValue331;
                  recoveredValue20 = recoveredValue332;
                  recoveredValue21 = recoveredValue333;
                  recoveredValue22 = recoveredValue334;
                  recoveredValue23 = recoveredValue335;
                  recoveredValue24 = recoveredValue336;
                  continue looprecoveredValue25;
               } else {
                  java.io.DataInputStream recoveredValue338 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue16));
                  java.io.DataInputStream recoveredValue339 = recoveredValue338;
                  long recoveredValue340 = ((java.io.DataInputStream)(recoveredValue338)).readLong();
                  int recoveredValue341 = (recoveredValue340 > 5279137264856878918L ? 1 : recoveredValue340 == 5279137264856878918L ? 0 : -1);
                  if (recoveredValue341 != 0) {
                     com.spire.presentation.packages.sprrgea recoveredValue342 = ((com.spire.presentation.packages.sprriea)(recoveredValue16)).spr_u244A__u00A9__uFEFF__u2014_();
                     com.spire.presentation.packages.sprrgea recoveredValue343 = recoveredValue342;
                     int recoveredValue344 = (int)(recoveredValue19);
                     int recoveredValue345 = (int)(recoveredValue20);
                     int recoveredValue346 = (int)(recoveredValue21);
                     int recoveredValue347 = (int)(recoveredValue22);
                     com.spire.presentation.packages.sprrgea recoveredValue348 = (com.spire.presentation.packages.sprrgea)(recoveredValue343);
                     com.spire.presentation.packages.sprrgea recoveredValue349 = (com.spire.presentation.packages.sprrgea)(recoveredValue342);
                     recoveredValue19 = recoveredValue344;
                     recoveredValue20 = recoveredValue345;
                     recoveredValue21 = recoveredValue346;
                     recoveredValue22 = recoveredValue347;
                     recoveredValue23 = recoveredValue348;
                     recoveredValue24 = recoveredValue349;
                     continue looprecoveredValue25;
                  } else {
                     int recoveredValue350 = ((java.io.DataInputStream)(recoveredValue339)).readInt();
                     if (recoveredValue350 != 1229735168) {
                        com.spire.presentation.packages.sprrgea recoveredValue351 = ((com.spire.presentation.packages.sprriea)(recoveredValue16)).spr_u244A__u00A9__uFEFF__u2014_();
                        com.spire.presentation.packages.sprrgea recoveredValue352 = recoveredValue351;
                        int recoveredValue353 = (int)(recoveredValue19);
                        int recoveredValue354 = (int)(recoveredValue20);
                        int recoveredValue355 = (int)(recoveredValue21);
                        int recoveredValue356 = (int)(recoveredValue22);
                        com.spire.presentation.packages.sprrgea recoveredValue357 = (com.spire.presentation.packages.sprrgea)(recoveredValue352);
                        com.spire.presentation.packages.sprrgea recoveredValue358 = (com.spire.presentation.packages.sprrgea)(recoveredValue351);
                        recoveredValue19 = recoveredValue353;
                        recoveredValue20 = recoveredValue354;
                        recoveredValue21 = recoveredValue355;
                        recoveredValue22 = recoveredValue356;
                        recoveredValue23 = recoveredValue357;
                        recoveredValue24 = recoveredValue358;
                        continue looprecoveredValue25;
                     } else {
                        int recoveredValue359 = ((java.io.DataInputStream)(recoveredValue339)).skipBytes((int)(2));
                        byte[] recoveredValue360 = new byte[512];
                        byte[] recoveredValue361 = recoveredValue360;
                        int recoveredValue362 = ((java.io.DataInputStream)(recoveredValue339)).read((byte[])(recoveredValue361));
                        int recoveredValue363 = recoveredValue362;
                        int recoveredValue364 = (int)(recoveredValue363);
                        int recoveredValue365 = (int)(recoveredValue363);
                        looprecoveredValue366: while (true) {
                           if (recoveredValue365 == -1) {
                              com.spire.presentation.packages.sprrgea recoveredValue367 = ((com.spire.presentation.packages.sprriea)(recoveredValue16)).spr_u244A__u00A9__uFEFF__u2014_();
                              com.spire.presentation.packages.sprrgea recoveredValue368 = recoveredValue367;
                              int recoveredValue369 = (int)(recoveredValue19);
                              int recoveredValue370 = (int)(recoveredValue20);
                              int recoveredValue371 = (int)(recoveredValue21);
                              int recoveredValue372 = (int)(recoveredValue22);
                              com.spire.presentation.packages.sprrgea recoveredValue373 = (com.spire.presentation.packages.sprrgea)(recoveredValue368);
                              com.spire.presentation.packages.sprrgea recoveredValue374 = (com.spire.presentation.packages.sprrgea)(recoveredValue367);
                              recoveredValue19 = recoveredValue369;
                              recoveredValue20 = recoveredValue370;
                              recoveredValue21 = recoveredValue371;
                              recoveredValue22 = recoveredValue372;
                              recoveredValue23 = recoveredValue373;
                              recoveredValue24 = recoveredValue374;
                              continue looprecoveredValue25;
                           } else {
                              ((java.io.ByteArrayOutputStream)(recoveredValue10)).write((byte[])(recoveredValue361), (int)(0), (int)(recoveredValue364));
                              int recoveredValue375 = ((java.io.DataInputStream)(recoveredValue339)).read((byte[])(recoveredValue361));
                              int recoveredValue376 = recoveredValue375;
                              int recoveredValue377 = (int)(recoveredValue376);
                              int recoveredValue378 = (int)(recoveredValue375);
                              recoveredValue364 = recoveredValue377;
                              recoveredValue365 = recoveredValue378;
                              continue looprecoveredValue366;
                           }
                        }
                     }
                  }
               }
            }
         }
         }
         byte[] recoveredValue380 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
         java.awt.color.ICC_Profile recoveredValue381 = this.spr_u2590__u00AC__uFEFF__u2014_((byte[])(recoveredValue380));
         java.awt.color.ICC_Profile recoveredValue382 = recoveredValue381;
         ((java.io.ByteArrayOutputStream)(recoveredValue10)).close();
         java.lang.Object recoveredValue383 = null;
         if (recoveredValue379 == 4) {
            if (recoveredValue21 == 0) {
               java.awt.color.ICC_Profile recoveredValue394;
               joinrecoveredValue384: {
         if (recoveredValue382 != null) {
                  recoveredValue394 = (java.awt.color.ICC_Profile)(recoveredValue382);
                  break joinrecoveredValue384;
               } else {
                  java.lang.String recoveredValue386 = "V.v#`:+\u0013w6r>k0";
                  java.lang.String recoveredValue387 = com.spire.presentation.packages.sprccb.spr_u2156__u201C_((java.lang.String)(recoveredValue386));
                  java.lang.String recoveredValue388 = "rswop.icm";
                  com.spire.presentation.packages.spreen recoveredValue389 = com.spire.presentation.packages.sprjqca.spr_u246B__u2159_((java.lang.String)(recoveredValue387), (java.lang.String)(recoveredValue388));
                  java.io.InputStream recoveredValue390 = ((com.spire.presentation.packages.spreen)(recoveredValue389)).spr_u2541__u2502_();
                  java.awt.color.ICC_Profile recoveredValue391 = java.awt.color.ICC_Profile.getInstance((java.io.InputStream)(recoveredValue390));
                  java.awt.color.ICC_Profile recoveredValue392 = recoveredValue391;
                  recoveredValue394 = (java.awt.color.ICC_Profile)(recoveredValue392);
                  break joinrecoveredValue384;
               }
               }
               switch ((int)(recoveredValue20)) {
                  case 0: default: {
                  javax.imageio.stream.ImageInputStream recoveredValue395 = ((com.spire.presentation.packages.sprlcea)(this)).spr_u201C_;
                  ((javax.imageio.stream.ImageInputStream)(recoveredValue395)).seek((long)(0L));
                  com.spire.presentation.packages.sprliea recoveredValue398 = new com.spire.presentation.packages.sprliea((javax.imageio.stream.ImageInputStream)((((com.spire.presentation.packages.sprlcea)(this)).spr_u201C_)));
                  com.spire.presentation.packages.sprylea recoveredValue399 = com.spire.presentation.packages.sprylea.spr_u2026_;
                  java.awt.image.BufferedImage recoveredValue400 = this.spr_u2508__u00AC__uFEFF__u2014_((java.io.InputStream)(recoveredValue398), (java.awt.color.ICC_Profile)(recoveredValue394), (com.spire.presentation.packages.sprylea)(recoveredValue399));
                  java.awt.image.BufferedImage recoveredValue401 = recoveredValue400;
                  java.awt.image.BufferedImage recoveredValue406 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(recoveredValue401)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(recoveredValue401)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(recoveredValue401)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue2));
                  return (java.awt.image.BufferedImage)(recoveredValue406);
                  }
                  case 1: {
                  java.io.IOException recoveredValue410 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprjpm.spr_u2156__u201C_((java.lang.String)(("\u0002Z9Z)92j{w4m{j.i+v)m>}"))))));
                  throw recoveredValue410;
                  }
                  case 2: {
                  javax.imageio.stream.ImageInputStream recoveredValue411 = ((com.spire.presentation.packages.sprlcea)(this)).spr_u201C_;
                  ((javax.imageio.stream.ImageInputStream)(recoveredValue411)).seek((long)(0L));
                  com.spire.presentation.packages.sprliea recoveredValue414 = new com.spire.presentation.packages.sprliea((javax.imageio.stream.ImageInputStream)((((com.spire.presentation.packages.sprlcea)(this)).spr_u201C_)));
                  com.spire.presentation.packages.sprylea recoveredValue420;
                  joinrecoveredValue415: {
            if ((arg0 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprylea recoveredValue416 = com.spire.presentation.packages.sprylea.spr_u2031_;
                     recoveredValue420 = (com.spire.presentation.packages.sprylea)(recoveredValue416);
                     break joinrecoveredValue415;
                  } else {
                     com.spire.presentation.packages.sprylea recoveredValue418 = com.spire.presentation.packages.sprylea.spr_u2026_;
                     recoveredValue420 = (com.spire.presentation.packages.sprylea)(recoveredValue418);
                     break joinrecoveredValue415;
                  }
                  }
                  java.awt.image.BufferedImage recoveredValue421 = this.spr_u2508__u00AC__uFEFF__u2014_((java.io.InputStream)(recoveredValue414), (java.awt.color.ICC_Profile)(recoveredValue394), (com.spire.presentation.packages.sprylea)(recoveredValue420));
                  java.awt.image.BufferedImage recoveredValue422 = recoveredValue421;
                  java.awt.image.BufferedImage recoveredValue427 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(recoveredValue422)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(recoveredValue422)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(recoveredValue422)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue2));
                  return (java.awt.image.BufferedImage)(recoveredValue427);
                  }
               }
            } else {
               if (!(recoveredValue20 == 2)) {
                  javax.imageio.stream.ImageInputStream recoveredValue428 = ((com.spire.presentation.packages.sprlcea)(this)).spr_u201C_;
                  ((javax.imageio.stream.ImageInputStream)(recoveredValue428)).seek((long)(0L));
                  java.awt.image.BufferedImage recoveredValue429 = this.spr_u21A1__u00A9__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (int)(recoveredValue20));
                  java.awt.image.BufferedImage recoveredValue430 = recoveredValue429;
                  java.awt.image.BufferedImage recoveredValue435 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(recoveredValue430)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(recoveredValue430)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(recoveredValue430)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue2));
                  return (java.awt.image.BufferedImage)(recoveredValue435);
               }
               java.awt.color.ICC_Profile recoveredValue446;
               joinrecoveredValue436: {
         if (recoveredValue382 != null) {
                  recoveredValue446 = (java.awt.color.ICC_Profile)(recoveredValue382);
                  break joinrecoveredValue436;
               } else {
                  java.lang.String recoveredValue438 = "V.v#`:+\u0013w6r>k0";
                  java.lang.String recoveredValue439 = com.spire.presentation.packages.sprccb.spr_u2156__u201C_((java.lang.String)(recoveredValue438));
                  java.lang.String recoveredValue440 = "rswop.icm";
                  com.spire.presentation.packages.spreen recoveredValue441 = com.spire.presentation.packages.sprjqca.spr_u246B__u2159_((java.lang.String)(recoveredValue439), (java.lang.String)(recoveredValue440));
                  java.io.InputStream recoveredValue442 = ((com.spire.presentation.packages.spreen)(recoveredValue441)).spr_u2541__u2502_();
                  java.awt.color.ICC_Profile recoveredValue443 = java.awt.color.ICC_Profile.getInstance((java.io.InputStream)(recoveredValue442));
                  java.awt.color.ICC_Profile recoveredValue444 = recoveredValue443;
                  recoveredValue446 = (java.awt.color.ICC_Profile)(recoveredValue444);
                  break joinrecoveredValue436;
               }
               }
               switch ((int)(recoveredValue20)) {
                  case 0: default: {
                  javax.imageio.stream.ImageInputStream recoveredValue447 = ((com.spire.presentation.packages.sprlcea)(this)).spr_u201C_;
                  ((javax.imageio.stream.ImageInputStream)(recoveredValue447)).seek((long)(0L));
                  com.spire.presentation.packages.sprliea recoveredValue450 = new com.spire.presentation.packages.sprliea((javax.imageio.stream.ImageInputStream)((((com.spire.presentation.packages.sprlcea)(this)).spr_u201C_)));
                  com.spire.presentation.packages.sprylea recoveredValue451 = com.spire.presentation.packages.sprylea.spr_u2026_;
                  java.awt.image.BufferedImage recoveredValue452 = this.spr_u2508__u00AC__uFEFF__u2014_((java.io.InputStream)(recoveredValue450), (java.awt.color.ICC_Profile)(recoveredValue446), (com.spire.presentation.packages.sprylea)(recoveredValue451));
                  java.awt.image.BufferedImage recoveredValue453 = recoveredValue452;
                  java.awt.image.BufferedImage recoveredValue458 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(recoveredValue453)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(recoveredValue453)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(recoveredValue453)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue2));
                  return (java.awt.image.BufferedImage)(recoveredValue458);
                  }
                  case 1: {
                  java.io.IOException recoveredValue462 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprjpm.spr_u2156__u201C_((java.lang.String)(("\u0002Z9Z)92j{w4m{j.i+v)m>}"))))));
                  throw recoveredValue462;
                  }
                  case 2: {
                  javax.imageio.stream.ImageInputStream recoveredValue463 = ((com.spire.presentation.packages.sprlcea)(this)).spr_u201C_;
                  ((javax.imageio.stream.ImageInputStream)(recoveredValue463)).seek((long)(0L));
                  com.spire.presentation.packages.sprliea recoveredValue466 = new com.spire.presentation.packages.sprliea((javax.imageio.stream.ImageInputStream)((((com.spire.presentation.packages.sprlcea)(this)).spr_u201C_)));
                  com.spire.presentation.packages.sprylea recoveredValue472;
                  joinrecoveredValue467: {
            if ((arg0 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprylea recoveredValue468 = com.spire.presentation.packages.sprylea.spr_u2031_;
                     recoveredValue472 = (com.spire.presentation.packages.sprylea)(recoveredValue468);
                     break joinrecoveredValue467;
                  } else {
                     com.spire.presentation.packages.sprylea recoveredValue470 = com.spire.presentation.packages.sprylea.spr_u2026_;
                     recoveredValue472 = (com.spire.presentation.packages.sprylea)(recoveredValue470);
                     break joinrecoveredValue467;
                  }
                  }
                  java.awt.image.BufferedImage recoveredValue473 = this.spr_u2508__u00AC__uFEFF__u2014_((java.io.InputStream)(recoveredValue466), (java.awt.color.ICC_Profile)(recoveredValue446), (com.spire.presentation.packages.sprylea)(recoveredValue472));
                  java.awt.image.BufferedImage recoveredValue474 = recoveredValue473;
                  java.awt.image.BufferedImage recoveredValue479 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(recoveredValue474)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(recoveredValue474)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(recoveredValue474)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue2));
                  return (java.awt.image.BufferedImage)(recoveredValue479);
                  }
               }
            }
         } else {
            javax.imageio.stream.ImageInputStream recoveredValue480 = ((com.spire.presentation.packages.sprlcea)(this)).spr_u201C_;
            ((javax.imageio.stream.ImageInputStream)(recoveredValue480)).seek((long)(0L));
            java.awt.image.BufferedImage recoveredValue505;
            joinrecoveredValue481: {
      if (recoveredValue379 != 3) {
               javax.imageio.stream.ImageInputStream recoveredValue482 = ((com.spire.presentation.packages.sprlcea)(this)).spr_u201C_;
               java.awt.image.BufferedImage recoveredValue483 = this.spr_u258E__u00AC__uFEFF__u2014_((javax.imageio.stream.ImageInputStream)(recoveredValue482));
               java.awt.image.BufferedImage recoveredValue484 = recoveredValue483;
               recoveredValue505 = (java.awt.image.BufferedImage)(recoveredValue484);
               break joinrecoveredValue481;
            } else {
               java.awt.image.BufferedImage recoveredValue503;
               joinrecoveredValue486: {
         if (recoveredValue382 == null) {
                  javax.imageio.stream.ImageInputStream recoveredValue487 = ((com.spire.presentation.packages.sprlcea)(this)).spr_u201C_;
                  java.awt.image.BufferedImage recoveredValue488 = this.spr_u258E__u00AC__uFEFF__u2014_((javax.imageio.stream.ImageInputStream)(recoveredValue487));
                  java.awt.image.BufferedImage recoveredValue489 = recoveredValue488;
                  recoveredValue503 = (java.awt.image.BufferedImage)(recoveredValue489);
                  break joinrecoveredValue486;
               } else {
                  com.spire.presentation.packages.sprliea recoveredValue493 = new com.spire.presentation.packages.sprliea((javax.imageio.stream.ImageInputStream)((((com.spire.presentation.packages.sprlcea)(this)).spr_u201C_)));
                  com.spire.presentation.packages.sprylea recoveredValue499;
                  joinrecoveredValue494: {
            if ((arg0 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprylea recoveredValue495 = com.spire.presentation.packages.sprylea.spr_u2031_;
                     recoveredValue499 = (com.spire.presentation.packages.sprylea)(recoveredValue495);
                     break joinrecoveredValue494;
                  } else {
                     com.spire.presentation.packages.sprylea recoveredValue497 = com.spire.presentation.packages.sprylea.spr_u2026_;
                     recoveredValue499 = (com.spire.presentation.packages.sprylea)(recoveredValue497);
                     break joinrecoveredValue494;
                  }
                  }
                  java.awt.image.BufferedImage recoveredValue500 = this.spr_u258C__u00AC__uFEFF__u2014_((java.io.InputStream)(recoveredValue493), (java.awt.color.ICC_Profile)((java.awt.color.ICC_Profile)(null)), (com.spire.presentation.packages.sprylea)(recoveredValue499), (boolean)(((0 & 1) != 0)));
                  java.awt.image.BufferedImage recoveredValue501 = recoveredValue500;
                  recoveredValue503 = (java.awt.image.BufferedImage)(recoveredValue501);
                  break joinrecoveredValue486;
               }
               }
               recoveredValue505 = (java.awt.image.BufferedImage)(recoveredValue503);
               break joinrecoveredValue481;
            }
            }
            java.awt.image.BufferedImage recoveredValue510 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(recoveredValue505)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(recoveredValue505)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(recoveredValue505)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue2));
            return (java.awt.image.BufferedImage)(recoveredValue510);
         }
      }
   }

   private static synchronized void spr_u2520__uFEFF__u2014__uFEFF__u2014_() {
      int recoveredValue0 = 32768;
      int[] recoveredValue1 = com.spire.presentation.packages.sprlcea.spr_u2046_;
      int recoveredValue2 = recoveredValue1[0];
      if (recoveredValue2 != 0) {
         return;
      } else {
         int recoveredValue3 = 0;
         int recoveredValue4 = -128;
         int recoveredValue5 = (int)(recoveredValue3);
         int recoveredValue6 = (int)(recoveredValue4);
         int recoveredValue7 = (int)(recoveredValue3);
         looprecoveredValue8: while (true) {
            if (recoveredValue7 > 255) {
               return;
            } else {
               int[] recoveredValue9 = com.spire.presentation.packages.sprlcea.spr_u2046_;
               double recoveredValue10 = (double)(recoveredValue6);
               double recoveredValue11 = (91881.972D * recoveredValue10);
               double recoveredValue12 = (double)(recoveredValue0);
               double recoveredValue13 = (recoveredValue11 + recoveredValue12);
               int recoveredValue14 = (int)(recoveredValue13);
               int recoveredValue15 = (recoveredValue14 >> 16);
               recoveredValue9[recoveredValue5] = recoveredValue15;
               int[] recoveredValue16 = com.spire.presentation.packages.sprlcea.spr_u201D_;
               double recoveredValue17 = (double)(recoveredValue6);
               double recoveredValue18 = (116130.292D * recoveredValue17);
               double recoveredValue19 = (double)(recoveredValue0);
               double recoveredValue20 = (recoveredValue18 + recoveredValue19);
               int recoveredValue21 = (int)(recoveredValue20);
               int recoveredValue22 = (recoveredValue21 >> 16);
               recoveredValue16[recoveredValue5] = recoveredValue22;
               int[] recoveredValue23 = com.spire.presentation.packages.sprlcea.spr_u2019_;
               int recoveredValue24 = (-46802 * recoveredValue6);
               recoveredValue23[recoveredValue5] = recoveredValue24;
               int[] recoveredValue25 = com.spire.presentation.packages.sprlcea.spr_u2031_;
               int recoveredValue26 = (-22554 * recoveredValue6);
               int recoveredValue27 = (recoveredValue26 + recoveredValue0);
               int recoveredValue28 = recoveredValue5 + (1);
               recoveredValue25[recoveredValue5] = recoveredValue27;
               int recoveredValue29 = recoveredValue6 + (1);
               int recoveredValue30 = (int)(recoveredValue28);
               int recoveredValue31 = (int)(recoveredValue29);
               int recoveredValue32 = (int)(recoveredValue28);
               recoveredValue5 = recoveredValue30;
               recoveredValue6 = recoveredValue31;
               recoveredValue7 = recoveredValue32;
               continue looprecoveredValue8;
            }
         }
      }
   }

   private static int[][] spr_u215D__u00AC__uFEFF__u2014_(java.awt.image.Raster arg0, int arg1, int arg2, boolean arg3) {
      int[] recoveredValue0 = (int[])((java.lang.Object)(null));
      int[] recoveredValue1 = ((java.awt.image.Raster)(arg0)).getSamples((int)(0), (int)(0), (int)(arg1), (int)(arg2), (int)(0), (int[])(recoveredValue0));
      int[] recoveredValue2 = recoveredValue1;
      int[] recoveredValue3 = (int[])((java.lang.Object)(null));
      int[] recoveredValue4 = ((java.awt.image.Raster)(arg0)).getSamples((int)(0), (int)(0), (int)(arg1), (int)(arg2), (int)(1), (int[])(recoveredValue3));
      int[] recoveredValue5 = recoveredValue4;
      int[] recoveredValue6 = (int[])((java.lang.Object)(null));
      int[] recoveredValue7 = ((java.awt.image.Raster)(arg0)).getSamples((int)(0), (int)(0), (int)(arg1), (int)(arg2), (int)(2), (int[])(recoveredValue6));
      int[] recoveredValue8 = recoveredValue7;
      java.lang.Object recoveredValue9 = null;
      int recoveredValue10 = ((java.awt.image.Raster)(arg0)).getNumBands();
      if (recoveredValue10 <= 3) {
         int recoveredValue11 = (arg1 * arg2);
         int[] recoveredValue12 = new int[recoveredValue11];
         int[] recoveredValue13 = recoveredValue12;
         int recoveredValue14 = 0;
         int recoveredValue15 = (int)(recoveredValue14);
         int recoveredValue16 = (int)(0);
         looprecoveredValue17: while (true) {
            int recoveredValue18 = recoveredValue13.length;
            if (recoveredValue16 >= recoveredValue18) {
               int[][] recoveredValue19 = new int[4][];
               ((java.lang.Object[])(recoveredValue19))[0] = recoveredValue2;
               ((java.lang.Object[])(recoveredValue19))[1] = recoveredValue5;
               ((java.lang.Object[])(recoveredValue19))[2] = recoveredValue8;
               ((java.lang.Object[])(recoveredValue19))[3] = recoveredValue13;
               return (int[][])(recoveredValue19);
            } else {
               int recoveredValue23;
               joinrecoveredValue20: {
         if ((arg3 ? 1 : 0) == 0) {
                  recoveredValue23 = (int)(255);
                  break joinrecoveredValue20;
               } else {
                  recoveredValue23 = (int)(0);
                  break joinrecoveredValue20;
               }
               }
               recoveredValue13[recoveredValue15] = recoveredValue23;
               int recoveredValue24 = recoveredValue15 + (1);
               int recoveredValue25 = (int)(recoveredValue24);
               int recoveredValue26 = (int)(recoveredValue24);
               recoveredValue15 = recoveredValue25;
               recoveredValue16 = recoveredValue26;
               continue looprecoveredValue17;
            }
         }
      } else {
         int[] recoveredValue27 = (int[])((java.lang.Object)(null));
         int[] recoveredValue28 = ((java.awt.image.Raster)(arg0)).getSamples((int)(0), (int)(0), (int)(arg1), (int)(arg2), (int)(3), (int[])(recoveredValue27));
         int[] recoveredValue29 = recoveredValue28;
         int[][] recoveredValue30 = new int[4][];
         ((java.lang.Object[])(recoveredValue30))[0] = recoveredValue2;
         ((java.lang.Object[])(recoveredValue30))[1] = recoveredValue5;
         ((java.lang.Object[])(recoveredValue30))[2] = recoveredValue8;
         ((java.lang.Object[])(recoveredValue30))[3] = recoveredValue29;
         return (int[][])(recoveredValue30);
      }
   }

   private static java.awt.image.Raster spr_u21C6__u00A9__uFEFF__u2014_(java.awt.image.Raster arg0) {
      com.spire.presentation.packages.sprlcea.spr_u2520__uFEFF__u2014__uFEFF__u2014_();
      int recoveredValue0 = ((java.awt.image.Raster)(arg0)).getWidth();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.awt.image.Raster)(arg0)).getHeight();
      int recoveredValue3 = recoveredValue2;
      int[][] recoveredValue4 = com.spire.presentation.packages.sprlcea.spr_u250A__u00AC__uFEFF__u2014_((java.awt.image.Raster)(arg0), (int)(recoveredValue1), (int)(recoveredValue3));
      int[][] recoveredValue5 = recoveredValue4;
      int[] recoveredValue6 = recoveredValue4[0];
      int recoveredValue7 = recoveredValue6.length;
      int[] recoveredValue8 = new int[recoveredValue7];
      int[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 0;
      int recoveredValue11 = (int)(recoveredValue10);
      int recoveredValue12 = (int)(0);
      looprecoveredValue13: while (true) {
         int[] recoveredValue14 = recoveredValue5[0];
         int recoveredValue15 = recoveredValue14.length;
         if (recoveredValue12 >= recoveredValue15) {
            java.awt.image.DataBufferInt recoveredValue18 = new java.awt.image.DataBufferInt((int[])(recoveredValue9), (int)((recoveredValue9.length)));
            int[] recoveredValue19 = new int[4];
            recoveredValue19[0] = -16777216;
            recoveredValue19[1] = 16711680;
            recoveredValue19[2] = 65280;
            recoveredValue19[3] = 255;
            java.awt.image.WritableRaster recoveredValue20 = java.awt.image.Raster.createPackedRaster((java.awt.image.DataBuffer)(recoveredValue18), (int)(recoveredValue1), (int)(recoveredValue3), (int)(recoveredValue1), (int[])(recoveredValue19), (java.awt.Point)(null));
            return (java.awt.image.Raster)(recoveredValue20);
         } else {
            int[] recoveredValue21 = recoveredValue5[0];
            int recoveredValue22 = recoveredValue21[recoveredValue11];
            int recoveredValue23 = recoveredValue22;
            int[] recoveredValue24 = recoveredValue5[1];
            int recoveredValue25 = recoveredValue24[recoveredValue11];
            int recoveredValue26 = recoveredValue25;
            int[] recoveredValue27 = recoveredValue5[2];
            int recoveredValue28 = recoveredValue27[recoveredValue11];
            int recoveredValue29 = recoveredValue28;
            int[] recoveredValue30 = com.spire.presentation.packages.sprlcea.spr_u2046_;
            int recoveredValue31 = recoveredValue30[recoveredValue29];
            int recoveredValue32 = (recoveredValue23 + recoveredValue31);
            int recoveredValue33 = (255 - recoveredValue32);
            int recoveredValue34 = recoveredValue33;
            int[] recoveredValue35 = com.spire.presentation.packages.sprlcea.spr_u2031_;
            int recoveredValue36 = recoveredValue35[recoveredValue26];
            int[] recoveredValue37 = com.spire.presentation.packages.sprlcea.spr_u2019_;
            int recoveredValue38 = recoveredValue37[recoveredValue29];
            int recoveredValue39 = (recoveredValue36 + recoveredValue38);
            int recoveredValue40 = (recoveredValue39 >> 16);
            int recoveredValue41 = (recoveredValue23 + recoveredValue40);
            int recoveredValue42 = (255 - recoveredValue41);
            int recoveredValue43 = recoveredValue42;
            int[] recoveredValue44 = com.spire.presentation.packages.sprlcea.spr_u201D_;
            int recoveredValue45 = recoveredValue44[recoveredValue26];
            int recoveredValue46 = (recoveredValue23 + recoveredValue45);
            int recoveredValue47 = (255 - recoveredValue46);
            int recoveredValue48 = recoveredValue47;
            int recoveredValue53;
            joinrecoveredValue49: {
      if (recoveredValue34 >= 0) {
               if (recoveredValue34 <= 255) {
                  recoveredValue53 = (int)(recoveredValue34);
                  break joinrecoveredValue49;
               } else {
                  recoveredValue53 = (int)(255);
                  break joinrecoveredValue49;
               }
            } else {
               recoveredValue53 = (int)(0);
               break joinrecoveredValue49;
            }
            }
            int recoveredValue54 = (recoveredValue53 << 24);
            int recoveredValue59;
            joinrecoveredValue55: {
      if (recoveredValue43 >= 0) {
               if (recoveredValue43 <= 255) {
                  recoveredValue59 = (int)(recoveredValue43);
                  break joinrecoveredValue55;
               } else {
                  recoveredValue59 = (int)(255);
                  break joinrecoveredValue55;
               }
            } else {
               recoveredValue59 = (int)(0);
               break joinrecoveredValue55;
            }
            }
            int recoveredValue60 = (recoveredValue59 << 16);
            int recoveredValue61 = (recoveredValue54 | recoveredValue60);
            int recoveredValue66;
            joinrecoveredValue62: {
      if (recoveredValue48 >= 0) {
               if (recoveredValue48 <= 255) {
                  recoveredValue66 = (int)(recoveredValue48);
                  break joinrecoveredValue62;
               } else {
                  recoveredValue66 = (int)(255);
                  break joinrecoveredValue62;
               }
            } else {
               recoveredValue66 = (int)(0);
               break joinrecoveredValue62;
            }
            }
            int recoveredValue67 = (recoveredValue66 << 8);
            int recoveredValue68 = (recoveredValue61 | recoveredValue67);
            int[] recoveredValue69 = recoveredValue5[3];
            int recoveredValue70 = recoveredValue69[recoveredValue11];
            int recoveredValue71 = (recoveredValue68 | recoveredValue70);
            int recoveredValue72 = recoveredValue11 + (1);
            recoveredValue9[recoveredValue11] = recoveredValue71;
            int recoveredValue73 = (int)(recoveredValue72);
            int recoveredValue74 = (int)(recoveredValue72);
            recoveredValue11 = recoveredValue73;
            recoveredValue12 = recoveredValue74;
            continue looprecoveredValue13;
         }
      }
   }

   private static java.awt.image.BufferedImage spr_u2109__u00AC__uFEFF__u2014_(java.awt.image.Raster arg0, java.awt.color.ICC_Profile arg1) throws java.io.IOException {
      java.awt.color.ICC_Profile recoveredValue10;
      joinrecoveredValue0: {
if (arg1 != null) {
         recoveredValue10 = (java.awt.color.ICC_Profile)(arg1);
         break joinrecoveredValue0;
      } else {
         java.lang.String recoveredValue2 = "\b`(m>tu])x,p5~";
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprjpm.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
         java.lang.String recoveredValue4 = "rswop.icm";
         com.spire.presentation.packages.spreen recoveredValue5 = com.spire.presentation.packages.sprjqca.spr_u246B__u2159_((java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue4));
         java.io.InputStream recoveredValue6 = ((com.spire.presentation.packages.spreen)(recoveredValue5)).spr_u2541__u2502_();
         java.awt.color.ICC_Profile recoveredValue7 = java.awt.color.ICC_Profile.getInstance((java.io.InputStream)(recoveredValue6));
         java.awt.color.ICC_Profile recoveredValue8 = recoveredValue7;
         recoveredValue10 = (java.awt.color.ICC_Profile)(recoveredValue8);
         break joinrecoveredValue0;
      }
      }
      int recoveredValue11 = ((java.awt.color.ICC_Profile)(recoveredValue10)).getProfileClass();
      java.awt.color.ICC_Profile recoveredValue21;
      joinrecoveredValue12: {
if (recoveredValue11 == 1) {
         recoveredValue21 = (java.awt.color.ICC_Profile)(recoveredValue10);
         break joinrecoveredValue12;
      } else {
         byte[] recoveredValue14 = ((java.awt.color.ICC_Profile)(recoveredValue10)).getData();
         byte[] recoveredValue15 = recoveredValue14;
         byte recoveredValue16 = recoveredValue14[64];
         if (recoveredValue16 != 0) {
            recoveredValue21 = (java.awt.color.ICC_Profile)(recoveredValue10);
            break joinrecoveredValue12;
         } else {
            com.spire.presentation.packages.sprlcea.spr_u2503__u2021_((int)(1835955314), (byte[])(recoveredValue15), (int)(12));
            java.awt.color.ICC_Profile recoveredValue18 = java.awt.color.ICC_Profile.getInstance((byte[])(recoveredValue15));
            java.awt.color.ICC_Profile recoveredValue19 = recoveredValue18;
            recoveredValue21 = (java.awt.color.ICC_Profile)(recoveredValue19);
            break joinrecoveredValue12;
         }
      }
      }
      java.awt.color.ICC_ColorSpace recoveredValue23 = new java.awt.color.ICC_ColorSpace((java.awt.color.ICC_Profile)(recoveredValue21));
      java.awt.color.ICC_ColorSpace recoveredValue24 = recoveredValue23;
      java.awt.image.BufferedImage recoveredValue28 = new java.awt.image.BufferedImage((int)((((java.awt.image.Raster)(arg0)).getWidth())), (int)((((java.awt.image.Raster)(arg0)).getHeight())), (int)(1));
      java.awt.image.WritableRaster recoveredValue29 = ((java.awt.image.BufferedImage)(recoveredValue28)).getRaster();
      java.awt.image.WritableRaster recoveredValue30 = recoveredValue29;
      java.awt.image.ColorModel recoveredValue31 = ((java.awt.image.BufferedImage)(recoveredValue28)).getColorModel();
      java.awt.color.ColorSpace recoveredValue32 = ((java.awt.image.ColorModel)(recoveredValue31)).getColorSpace();
      java.awt.color.ColorSpace recoveredValue33 = recoveredValue32;
      java.awt.image.ColorConvertOp recoveredValue35 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue24), (java.awt.color.ColorSpace)(recoveredValue33), (java.awt.RenderingHints)(null));
      java.awt.image.WritableRaster recoveredValue36 = ((java.awt.image.ColorConvertOp)(recoveredValue35)).filter((java.awt.image.Raster)(arg0), (java.awt.image.WritableRaster)(recoveredValue30));
      return (java.awt.image.BufferedImage)(recoveredValue28);
   }

   private java.awt.image.BufferedImage spr_u258E__u00AC__uFEFF__u2014_(javax.imageio.stream.ImageInputStream arg0) throws java.io.IOException {
      java.lang.Object recoveredValue0 = super.getInput();
      javax.imageio.stream.ImageInputStream recoveredValue1 = (javax.imageio.stream.ImageInputStream)((java.lang.Object)(recoveredValue0));
      javax.imageio.stream.ImageInputStream recoveredValue2 = recoveredValue1;
      super.setInput((java.lang.Object)(arg0));
      java.awt.image.BufferedImage recoveredValue8;
      tryExitrecoveredValue3: {
try {
         ((com.spire.presentation.packages.sprlcea)(this)).spr_u00B6_ = ((0 & 1) != 0);
         java.awt.image.BufferedImage recoveredValue4 = super.read((int)(0), (javax.imageio.ImageReadParam)(null));
         java.awt.image.BufferedImage recoveredValue5 = recoveredValue4;
         recoveredValue8 = (java.awt.image.BufferedImage)(recoveredValue5);
         break tryExitrecoveredValue3;
      } catch (java.lang.Throwable recoveredValue7) {
         super.setInput((java.lang.Object)(recoveredValue2));
         ((com.spire.presentation.packages.sprlcea)(this)).spr_u00B6_ = ((1 & 1) != 0);
         throw recoveredValue7;
      }
      }
      super.setInput((java.lang.Object)(recoveredValue2));
      ((com.spire.presentation.packages.sprlcea)(this)).spr_u00B6_ = ((1 & 1) != 0);
      return (java.awt.image.BufferedImage)(recoveredValue8);
   }

   private static int[][] spr_u250A__u00AC__uFEFF__u2014_(java.awt.image.Raster arg0, int arg1, int arg2) {
      int[][] recoveredValue0 = com.spire.presentation.packages.sprlcea.spr_u215D__u00AC__uFEFF__u2014_((java.awt.image.Raster)(arg0), (int)(arg1), (int)(arg2), (boolean)(((0 & 1) != 0)));
      return (int[][])(recoveredValue0);
   }

   private static java.awt.image.Raster spr_u215A__u00AC__uFEFF__u2014_(java.awt.image.Raster arg0) {
      com.spire.presentation.packages.sprlcea.spr_u2520__uFEFF__u2014__uFEFF__u2014_();
      int recoveredValue0 = ((java.awt.image.Raster)(arg0)).getWidth();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.awt.image.Raster)(arg0)).getHeight();
      int recoveredValue3 = recoveredValue2;
      int[][] recoveredValue4 = com.spire.presentation.packages.sprlcea.spr_u250A__u00AC__uFEFF__u2014_((java.awt.image.Raster)(arg0), (int)(recoveredValue1), (int)(recoveredValue3));
      int[][] recoveredValue5 = recoveredValue4;
      int[] recoveredValue6 = recoveredValue4[0];
      int recoveredValue7 = recoveredValue6.length;
      int[] recoveredValue8 = new int[recoveredValue7];
      int[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 0;
      int recoveredValue11 = (int)(recoveredValue10);
      int recoveredValue12 = (int)(0);
      looprecoveredValue13: while (true) {
         int[] recoveredValue14 = recoveredValue5[0];
         int recoveredValue15 = recoveredValue14.length;
         if (recoveredValue12 >= recoveredValue15) {
            java.awt.image.DataBufferInt recoveredValue18 = new java.awt.image.DataBufferInt((int[])(recoveredValue9), (int)((recoveredValue9.length)));
            int[] recoveredValue19 = new int[4];
            recoveredValue19[0] = -16777216;
            recoveredValue19[1] = 16711680;
            recoveredValue19[2] = 65280;
            recoveredValue19[3] = 255;
            java.awt.image.WritableRaster recoveredValue20 = java.awt.image.Raster.createPackedRaster((java.awt.image.DataBuffer)(recoveredValue18), (int)(recoveredValue1), (int)(recoveredValue3), (int)(recoveredValue1), (int[])(recoveredValue19), (java.awt.Point)(null));
            return (java.awt.image.Raster)(recoveredValue20);
         } else {
            int[] recoveredValue21 = recoveredValue5[0];
            int recoveredValue22 = recoveredValue21[recoveredValue11];
            int recoveredValue23 = (255 - recoveredValue22);
            int recoveredValue24 = recoveredValue23;
            int[] recoveredValue25 = recoveredValue5[1];
            int recoveredValue26 = recoveredValue25[recoveredValue11];
            int recoveredValue27 = (255 - recoveredValue26);
            int recoveredValue28 = recoveredValue27;
            int[] recoveredValue29 = recoveredValue5[2];
            int recoveredValue30 = recoveredValue29[recoveredValue11];
            int recoveredValue31 = (255 - recoveredValue30);
            int recoveredValue32 = recoveredValue31;
            int[] recoveredValue33 = com.spire.presentation.packages.sprlcea.spr_u2046_;
            int recoveredValue34 = recoveredValue33[recoveredValue32];
            int recoveredValue35 = (recoveredValue24 + recoveredValue34);
            int recoveredValue36 = (255 - recoveredValue35);
            int recoveredValue37 = recoveredValue36;
            int[] recoveredValue38 = com.spire.presentation.packages.sprlcea.spr_u2031_;
            int recoveredValue39 = recoveredValue38[recoveredValue28];
            int[] recoveredValue40 = com.spire.presentation.packages.sprlcea.spr_u2019_;
            int recoveredValue41 = recoveredValue40[recoveredValue32];
            int recoveredValue42 = (recoveredValue39 + recoveredValue41);
            int recoveredValue43 = (recoveredValue42 >> 16);
            int recoveredValue44 = (recoveredValue24 + recoveredValue43);
            int recoveredValue45 = (255 - recoveredValue44);
            int recoveredValue46 = recoveredValue45;
            int[] recoveredValue47 = com.spire.presentation.packages.sprlcea.spr_u201D_;
            int recoveredValue48 = recoveredValue47[recoveredValue28];
            int recoveredValue49 = (recoveredValue24 + recoveredValue48);
            int recoveredValue50 = (255 - recoveredValue49);
            int recoveredValue51 = recoveredValue50;
            int recoveredValue56;
            joinrecoveredValue52: {
      if (recoveredValue37 >= 0) {
               if (recoveredValue37 <= 255) {
                  recoveredValue56 = (int)(recoveredValue37);
                  break joinrecoveredValue52;
               } else {
                  recoveredValue56 = (int)(255);
                  break joinrecoveredValue52;
               }
            } else {
               recoveredValue56 = (int)(0);
               break joinrecoveredValue52;
            }
            }
            int recoveredValue57 = (recoveredValue56 << 24);
            int recoveredValue62;
            joinrecoveredValue58: {
      if (recoveredValue46 >= 0) {
               if (recoveredValue46 <= 255) {
                  recoveredValue62 = (int)(recoveredValue46);
                  break joinrecoveredValue58;
               } else {
                  recoveredValue62 = (int)(255);
                  break joinrecoveredValue58;
               }
            } else {
               recoveredValue62 = (int)(0);
               break joinrecoveredValue58;
            }
            }
            int recoveredValue63 = (recoveredValue62 << 16);
            int recoveredValue64 = (recoveredValue57 | recoveredValue63);
            int recoveredValue69;
            joinrecoveredValue65: {
      if (recoveredValue51 >= 0) {
               if (recoveredValue51 <= 255) {
                  recoveredValue69 = (int)(recoveredValue51);
                  break joinrecoveredValue65;
               } else {
                  recoveredValue69 = (int)(255);
                  break joinrecoveredValue65;
               }
            } else {
               recoveredValue69 = (int)(0);
               break joinrecoveredValue65;
            }
            }
            int recoveredValue70 = (recoveredValue69 << 8);
            int recoveredValue71 = (recoveredValue64 | recoveredValue70);
            int[] recoveredValue72 = recoveredValue5[3];
            int recoveredValue73 = recoveredValue72[recoveredValue11];
            int recoveredValue74 = (255 - recoveredValue73);
            int recoveredValue75 = (recoveredValue71 | recoveredValue74);
            int recoveredValue76 = recoveredValue11 + (1);
            recoveredValue9[recoveredValue11] = recoveredValue75;
            int recoveredValue77 = (int)(recoveredValue76);
            int recoveredValue78 = (int)(recoveredValue76);
            recoveredValue11 = recoveredValue77;
            recoveredValue12 = recoveredValue78;
            continue looprecoveredValue13;
         }
      }
   }

   private static java.awt.image.BufferedImage spr_u25A0__u00AC__uFEFF__u2014_(java.awt.image.Raster arg0, java.awt.color.ICC_Profile arg1) {
      java.awt.image.BufferedImage recoveredValue0 = com.spire.presentation.packages.sprlcea.spr_u233C__u00A9__uFEFF__u2014_((java.awt.image.Raster)(arg0), (java.awt.color.ICC_Profile)(arg1), (boolean)(((1 & 1) != 0)));
      return (java.awt.image.BufferedImage)(recoveredValue0);
   }

   private java.awt.image.BufferedImage spr_u258C__u00AC__uFEFF__u2014_(java.io.InputStream arg0, java.awt.color.ICC_Profile arg1, com.spire.presentation.packages.sprylea arg2, boolean arg3) throws java.io.IOException {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof javax.imageio.stream.ImageInputStream);
      javax.imageio.stream.ImageInputStream recoveredValue6;
      joinrecoveredValue1: {
if ((recoveredValue0 ? 1 : 0) == 0) {
         javax.imageio.stream.ImageInputStream recoveredValue2 = javax.imageio.ImageIO.createImageInputStream((java.lang.Object)(arg0));
         recoveredValue6 = (javax.imageio.stream.ImageInputStream)(recoveredValue2);
         break joinrecoveredValue1;
      } else {
         javax.imageio.stream.ImageInputStream recoveredValue4 = (javax.imageio.stream.ImageInputStream)((java.lang.Object)(arg0));
         recoveredValue6 = (javax.imageio.stream.ImageInputStream)(recoveredValue4);
         break joinrecoveredValue1;
      }
      }
      javax.imageio.stream.ImageInputStream recoveredValue7 = recoveredValue6;
      java.lang.Object recoveredValue8 = super.getInput();
      javax.imageio.stream.ImageInputStream recoveredValue9 = (javax.imageio.stream.ImageInputStream)((java.lang.Object)(recoveredValue8));
      javax.imageio.stream.ImageInputStream recoveredValue10 = recoveredValue9;
      super.setInput((java.lang.Object)(recoveredValue7));
      java.awt.image.Raster recoveredValue16;
      tryExitrecoveredValue11: {
try {
         java.awt.image.Raster recoveredValue12 = super.readRaster((int)(0), (javax.imageio.ImageReadParam)(null));
         java.awt.image.Raster recoveredValue13 = recoveredValue12;
         recoveredValue16 = (java.awt.image.Raster)(recoveredValue13);
         break tryExitrecoveredValue11;
      } catch (java.lang.Throwable recoveredValue15) {
         super.setInput((java.lang.Object)(recoveredValue10));
         throw recoveredValue15;
      }
      }
      super.setInput((java.lang.Object)(recoveredValue10));
      java.lang.Object recoveredValue17 = null;
      int[] recoveredValue18 = com.spire.presentation.packages.sprfgea.spr_u2031_;
      int recoveredValue19 = ((com.spire.presentation.packages.sprylea)(arg2)).ordinal();
      int recoveredValue20 = recoveredValue18[recoveredValue19];
      switch ((int)(recoveredValue20)) {
         case 1: {
         java.awt.image.Raster recoveredValue21 = (java.awt.image.Raster)(recoveredValue16);
         java.lang.Object recoveredValue22 = (java.lang.Object)((java.lang.Object)(recoveredValue17));
         java.awt.image.Raster recoveredValue23 = (java.awt.image.Raster)(recoveredValue16);
         looprecoveredValue24: while (true) {
            if (!(0 != 0)) {
               java.awt.image.BufferedImage recoveredValue25 = com.spire.presentation.packages.sprlcea.spr_u2517__u00AC__uFEFF__u2014_((java.awt.image.Raster)(recoveredValue23), (java.awt.color.ICC_Profile)(arg1));
               java.awt.image.BufferedImage recoveredValue26 = recoveredValue25;
               return (java.awt.image.BufferedImage)(recoveredValue25);
            }
            java.awt.image.Raster recoveredValue27 = (java.awt.image.Raster)(recoveredValue21);
            java.lang.Object recoveredValue28 = (java.lang.Object)((java.lang.Object)(recoveredValue22));
            java.awt.image.Raster recoveredValue29 = (java.awt.image.Raster)(recoveredValue23);
            recoveredValue21 = recoveredValue27;
            recoveredValue22 = recoveredValue28;
            recoveredValue23 = recoveredValue29;
            continue looprecoveredValue24;
         }
         }
         case 2: {
         java.awt.image.Raster recoveredValue30 = com.spire.presentation.packages.sprlcea.spr_u215A__u00AC__uFEFF__u2014_((java.awt.image.Raster)(recoveredValue16));
         java.awt.image.Raster recoveredValue31 = recoveredValue30;
         java.awt.image.BufferedImage recoveredValue32 = com.spire.presentation.packages.sprlcea.spr_u233C__u00A9__uFEFF__u2014_((java.awt.image.Raster)(recoveredValue30), (java.awt.color.ICC_Profile)(arg1), (boolean)(arg3));
         java.awt.image.BufferedImage recoveredValue33 = recoveredValue32;
         return (java.awt.image.BufferedImage)(recoveredValue32);
         }
         case 3: {
         java.awt.image.BufferedImage recoveredValue34 = com.spire.presentation.packages.sprlcea.spr_u252F__u00AC__uFEFF__u2014_((java.awt.image.Raster)(recoveredValue16), (java.awt.color.ICC_Profile)(arg1));
         java.awt.image.BufferedImage recoveredValue35 = recoveredValue34;
         return (java.awt.image.BufferedImage)(recoveredValue34);
         }
         case 4: {
         java.awt.image.WritableRaster recoveredValue36 = ((java.awt.image.Raster)(recoveredValue16)).createCompatibleWritableRaster();
         java.awt.image.WritableRaster recoveredValue37 = com.spire.presentation.packages.sprlcea.spr_u2550__u00AC__uFEFF__u2014_((java.awt.image.WritableRaster)(recoveredValue36));
         java.awt.image.WritableRaster recoveredValue38 = recoveredValue37;
         java.awt.image.BufferedImage recoveredValue39 = com.spire.presentation.packages.sprlcea.spr_u25A0__u00AC__uFEFF__u2014_((java.awt.image.Raster)(recoveredValue37), (java.awt.color.ICC_Profile)(arg1));
         java.awt.image.BufferedImage recoveredValue40 = recoveredValue39;
         return (java.awt.image.BufferedImage)(recoveredValue40);
         }
         default: {
         return (java.awt.image.BufferedImage)((java.awt.image.BufferedImage)(recoveredValue17));
         }
      }
   }

   private static java.awt.image.BufferedImage spr_u233C__u00A9__uFEFF__u2014_(java.awt.image.Raster arg0, java.awt.color.ICC_Profile arg1, boolean arg2) {
      int recoveredValue0 = ((java.awt.image.Raster)(arg0)).getWidth();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.awt.image.Raster)(arg0)).getHeight();
      int recoveredValue3 = recoveredValue2;
      if (!(arg1 == null)) {
         java.awt.color.ICC_ColorSpace recoveredValue5 = new java.awt.color.ICC_ColorSpace((java.awt.color.ICC_Profile)(arg1));
         java.awt.color.ICC_ColorSpace recoveredValue6 = recoveredValue5;
         java.awt.image.BufferedImage recoveredValue8 = new java.awt.image.BufferedImage((int)(recoveredValue1), (int)(recoveredValue3), (int)(1));
         java.awt.image.BufferedImage recoveredValue9 = recoveredValue8;
         java.awt.image.WritableRaster recoveredValue10 = ((java.awt.image.BufferedImage)(recoveredValue8)).getRaster();
         java.awt.image.WritableRaster recoveredValue11 = recoveredValue10;
         java.awt.image.ColorModel recoveredValue12 = ((java.awt.image.BufferedImage)(recoveredValue8)).getColorModel();
         java.awt.color.ColorSpace recoveredValue13 = ((java.awt.image.ColorModel)(recoveredValue12)).getColorSpace();
         java.awt.color.ColorSpace recoveredValue14 = recoveredValue13;
         java.awt.image.ColorConvertOp recoveredValue16 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue6), (java.awt.color.ColorSpace)(recoveredValue14), (java.awt.RenderingHints)(null));
         java.awt.image.ColorConvertOp recoveredValue17 = recoveredValue16;
         java.awt.image.WritableRaster recoveredValue18 = ((java.awt.image.ColorConvertOp)(recoveredValue16)).filter((java.awt.image.Raster)(arg0), (java.awt.image.WritableRaster)(recoveredValue11));
         return (java.awt.image.BufferedImage)(recoveredValue8);
      }
      int recoveredValue19 = (recoveredValue1 * recoveredValue3);
      int[] recoveredValue20 = new int[recoveredValue19];
      int[] recoveredValue21 = recoveredValue20;
      int[][] recoveredValue22 = com.spire.presentation.packages.sprlcea.spr_u215D__u00AC__uFEFF__u2014_((java.awt.image.Raster)(arg0), (int)(recoveredValue1), (int)(recoveredValue3), (boolean)(arg2));
      int[][] recoveredValue23 = recoveredValue22;
      int recoveredValue24 = 0;
      int[] recoveredValue25 = recoveredValue23[0];
      int recoveredValue26 = recoveredValue25.length;
      int recoveredValue27 = recoveredValue26;
      int recoveredValue28 = (int)(recoveredValue24);
      int recoveredValue29 = (int)(recoveredValue24);
      looprecoveredValue30: while (true) {
         if (recoveredValue29 >= recoveredValue27) {
            java.awt.image.DataBufferInt recoveredValue33 = new java.awt.image.DataBufferInt((int[])(recoveredValue21), (int)((recoveredValue21.length)));
            int[] recoveredValue34 = new int[3];
            recoveredValue34[0] = 16711680;
            recoveredValue34[1] = 65280;
            recoveredValue34[2] = 255;
            java.awt.image.WritableRaster recoveredValue35 = java.awt.image.Raster.createPackedRaster((java.awt.image.DataBuffer)(recoveredValue33), (int)(recoveredValue1), (int)(recoveredValue3), (int)(recoveredValue1), (int[])(recoveredValue34), (java.awt.Point)(null));
            java.awt.image.WritableRaster recoveredValue36 = recoveredValue35;
            java.awt.image.DirectColorModel recoveredValue39 = new java.awt.image.DirectColorModel((java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1000)))), (int)(24), (int)(16711680), (int)(65280), (int)(255), (int)(0), (boolean)(((0 & 1) != 0)), (int)(3));
            java.awt.image.DirectColorModel recoveredValue40 = recoveredValue39;
            java.awt.image.BufferedImage recoveredValue43 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)(recoveredValue40), (java.awt.image.WritableRaster)(((java.awt.image.WritableRaster)((java.lang.Object)(recoveredValue36)))), (boolean)(((1 & 1) != 0)), (java.util.Hashtable)(null));
            java.awt.image.BufferedImage recoveredValue44 = recoveredValue43;
            return (java.awt.image.BufferedImage)(recoveredValue43);
         } else {
            int[] recoveredValue45 = recoveredValue23[3];
            int recoveredValue46 = recoveredValue45[recoveredValue28];
            int recoveredValue47 = recoveredValue46;
            joinrecoveredValue48: {
      if ((arg2 ? 1 : 0) == 0) {
               int[] recoveredValue49 = recoveredValue23[0];
               int recoveredValue50 = recoveredValue49[recoveredValue28];
               int recoveredValue51 = (recoveredValue50 + recoveredValue47);
               int recoveredValue52 = java.lang.Math.min((int)(255), (int)(recoveredValue51));
               int recoveredValue53 = (recoveredValue52 << 16);
               int[] recoveredValue54 = recoveredValue23[1];
               int recoveredValue55 = recoveredValue54[recoveredValue28];
               int recoveredValue56 = (recoveredValue55 + recoveredValue47);
               int recoveredValue57 = java.lang.Math.min((int)(255), (int)(recoveredValue56));
               int recoveredValue58 = (recoveredValue57 << 8);
               int recoveredValue59 = (recoveredValue53 | recoveredValue58);
               int[] recoveredValue60 = recoveredValue23[2];
               int recoveredValue61 = recoveredValue60[recoveredValue28];
               int recoveredValue62 = (recoveredValue61 + recoveredValue47);
               int recoveredValue63 = java.lang.Math.min((int)(255), (int)(recoveredValue62));
               int recoveredValue64 = (recoveredValue59 | recoveredValue63);
               recoveredValue21[recoveredValue28] = recoveredValue64;
               
               break joinrecoveredValue48;
            } else {
               int[] recoveredValue66 = recoveredValue23[0];
               int recoveredValue67 = recoveredValue66[recoveredValue28];
               int recoveredValue68 = (recoveredValue67 + recoveredValue47);
               int recoveredValue69 = java.lang.Math.min((int)(255), (int)(recoveredValue68));
               int recoveredValue70 = (255 - recoveredValue69);
               int recoveredValue71 = (recoveredValue70 << 16);
               int[] recoveredValue72 = recoveredValue23[1];
               int recoveredValue73 = recoveredValue72[recoveredValue28];
               int recoveredValue74 = (recoveredValue73 + recoveredValue47);
               int recoveredValue75 = java.lang.Math.min((int)(255), (int)(recoveredValue74));
               int recoveredValue76 = (255 - recoveredValue75);
               int recoveredValue77 = (recoveredValue76 << 8);
               int recoveredValue78 = (recoveredValue71 | recoveredValue77);
               int[] recoveredValue79 = recoveredValue23[2];
               int recoveredValue80 = recoveredValue79[recoveredValue28];
               int recoveredValue81 = (recoveredValue80 + recoveredValue47);
               int recoveredValue82 = java.lang.Math.min((int)(255), (int)(recoveredValue81));
               int recoveredValue83 = (255 - recoveredValue82);
               int recoveredValue84 = (recoveredValue78 | recoveredValue83);
               recoveredValue21[recoveredValue28] = recoveredValue84;
               
               break joinrecoveredValue48;
            }
            }
            int recoveredValue86 = recoveredValue28 + (1);
            int recoveredValue87 = (int)(recoveredValue86);
            int recoveredValue88 = (int)(recoveredValue86);
            recoveredValue28 = recoveredValue87;
            recoveredValue29 = recoveredValue88;
            continue looprecoveredValue30;
         }
      }
   }

   private static java.awt.image.BufferedImage spr_u252F__u00AC__uFEFF__u2014_(java.awt.image.Raster arg0, java.awt.color.ICC_Profile arg1) {
      if (!(arg1 == null)) {
         java.awt.image.Raster recoveredValue0 = com.spire.presentation.packages.sprlcea.spr_u21C6__u00A9__uFEFF__u2014_((java.awt.image.Raster)(arg0));
         java.awt.image.Raster recoveredValue1 = recoveredValue0;
         java.awt.image.BufferedImage recoveredValue2 = com.spire.presentation.packages.sprlcea.spr_u25A0__u00AC__uFEFF__u2014_((java.awt.image.Raster)(recoveredValue0), (java.awt.color.ICC_Profile)(arg1));
         java.awt.image.BufferedImage recoveredValue3 = recoveredValue2;
         return (java.awt.image.BufferedImage)(recoveredValue2);
      }
      int recoveredValue4 = ((java.awt.image.Raster)(arg0)).getWidth();
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((java.awt.image.Raster)(arg0)).getHeight();
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (recoveredValue5 * recoveredValue7);
      int[] recoveredValue9 = new int[recoveredValue8];
      int[] recoveredValue10 = recoveredValue9;
      int[][] recoveredValue11 = com.spire.presentation.packages.sprlcea.spr_u250A__u00AC__uFEFF__u2014_((java.awt.image.Raster)(arg0), (int)(recoveredValue5), (int)(recoveredValue7));
      int[][] recoveredValue12 = recoveredValue11;
      int recoveredValue13 = 0;
      int[] recoveredValue14 = recoveredValue12[0];
      int recoveredValue15 = recoveredValue14.length;
      int recoveredValue16 = recoveredValue15;
      int recoveredValue17 = (int)(recoveredValue13);
      int recoveredValue18 = (int)(recoveredValue13);
      looprecoveredValue19: while (true) {
         if (recoveredValue18 >= recoveredValue16) {
            java.awt.image.DataBufferInt recoveredValue22 = new java.awt.image.DataBufferInt((int[])(recoveredValue10), (int)((recoveredValue10.length)));
            int[] recoveredValue23 = new int[3];
            recoveredValue23[0] = 16711680;
            recoveredValue23[1] = 65280;
            recoveredValue23[2] = 255;
            java.awt.image.WritableRaster recoveredValue24 = java.awt.image.Raster.createPackedRaster((java.awt.image.DataBuffer)(recoveredValue22), (int)(recoveredValue5), (int)(recoveredValue7), (int)(recoveredValue5), (int[])(recoveredValue23), (java.awt.Point)(null));
            java.awt.image.WritableRaster recoveredValue25 = recoveredValue24;
            java.awt.color.ColorSpace recoveredValue26 = java.awt.color.ColorSpace.getInstance((int)(1000));
            java.awt.color.ColorSpace recoveredValue27 = recoveredValue26;
            java.awt.image.DirectColorModel recoveredValue29 = new java.awt.image.DirectColorModel((java.awt.color.ColorSpace)(recoveredValue27), (int)(24), (int)(16711680), (int)(65280), (int)(255), (int)(0), (boolean)(((0 & 1) != 0)), (int)(3));
            java.awt.image.DirectColorModel recoveredValue30 = recoveredValue29;
            java.awt.image.BufferedImage recoveredValue33 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)(recoveredValue30), (java.awt.image.WritableRaster)(((java.awt.image.WritableRaster)((java.lang.Object)(recoveredValue25)))), (boolean)(((1 & 1) != 0)), (java.util.Hashtable)(null));
            java.awt.image.BufferedImage recoveredValue34 = recoveredValue33;
            return (java.awt.image.BufferedImage)(recoveredValue33);
         } else {
            int[] recoveredValue35 = recoveredValue12[3];
            int recoveredValue36 = recoveredValue35[recoveredValue17];
            float recoveredValue37 = (float)(recoveredValue36);
            float recoveredValue38 = recoveredValue37;
            int[] recoveredValue39 = recoveredValue12[0];
            int recoveredValue40 = recoveredValue39[recoveredValue17];
            float recoveredValue41 = (float)(recoveredValue40);
            float recoveredValue42 = recoveredValue41;
            int[] recoveredValue43 = recoveredValue12[1];
            int recoveredValue44 = recoveredValue43[recoveredValue17];
            float recoveredValue45 = (float)(recoveredValue44);
            float recoveredValue46 = recoveredValue45;
            int[] recoveredValue47 = recoveredValue12[2];
            int recoveredValue48 = recoveredValue47[recoveredValue17];
            float recoveredValue49 = (float)(recoveredValue48);
            float recoveredValue50 = recoveredValue49;
            float recoveredValue51 = (recoveredValue50 - 128.0F);
            float recoveredValue52 = (1.4019999504089355F * recoveredValue51);
            float recoveredValue53 = (recoveredValue42 + recoveredValue52);
            float recoveredValue54 = (recoveredValue53 - recoveredValue38);
            float recoveredValue55 = recoveredValue54;
            float recoveredValue56 = (recoveredValue46 - 128.0F);
            float recoveredValue57 = (0.3441399931907654F * recoveredValue56);
            float recoveredValue58 = (recoveredValue42 - recoveredValue57);
            float recoveredValue59 = (recoveredValue50 - 128.0F);
            float recoveredValue60 = (0.714139997959137F * recoveredValue59);
            float recoveredValue61 = (recoveredValue58 - recoveredValue60);
            float recoveredValue62 = (recoveredValue61 - recoveredValue38);
            float recoveredValue63 = recoveredValue62;
            float recoveredValue64 = (recoveredValue46 - 128.0F);
            float recoveredValue65 = (1.7719999551773071F * recoveredValue64);
            float recoveredValue66 = (recoveredValue42 + recoveredValue65);
            float recoveredValue67 = (recoveredValue66 - recoveredValue38);
            float recoveredValue68 = recoveredValue67;
            int recoveredValue69 = (recoveredValue55 < 0.0F ? -1 : recoveredValue55 == 0.0F ? 0 : 1);
            int recoveredValue77;
            joinrecoveredValue70: {
      if (recoveredValue69 >= 0) {
               int recoveredValue71 = (recoveredValue55 > 255.0F ? 1 : recoveredValue55 == 255.0F ? 0 : -1);
               if (recoveredValue71 <= 0) {
                  float recoveredValue72 = (recoveredValue55 + 0.5F);
                  int recoveredValue73 = (int)(recoveredValue72);
                  recoveredValue77 = (int)(recoveredValue73);
                  break joinrecoveredValue70;
               } else {
                  recoveredValue77 = (int)(255);
                  break joinrecoveredValue70;
               }
            } else {
               recoveredValue77 = (int)(0);
               break joinrecoveredValue70;
            }
            }
            int recoveredValue78 = (255 & recoveredValue77);
            int recoveredValue79 = (recoveredValue78 << 16);
            int recoveredValue80 = (recoveredValue63 < 0.0F ? -1 : recoveredValue63 == 0.0F ? 0 : 1);
            int recoveredValue88;
            joinrecoveredValue81: {
      if (recoveredValue80 >= 0) {
               int recoveredValue82 = (recoveredValue63 > 255.0F ? 1 : recoveredValue63 == 255.0F ? 0 : -1);
               if (recoveredValue82 <= 0) {
                  float recoveredValue83 = (recoveredValue63 + 0.5F);
                  int recoveredValue84 = (int)(recoveredValue83);
                  recoveredValue88 = (int)(recoveredValue84);
                  break joinrecoveredValue81;
               } else {
                  recoveredValue88 = (int)(255);
                  break joinrecoveredValue81;
               }
            } else {
               recoveredValue88 = (int)(0);
               break joinrecoveredValue81;
            }
            }
            int recoveredValue89 = (255 & recoveredValue88);
            int recoveredValue90 = (recoveredValue89 << 8);
            int recoveredValue91 = (recoveredValue79 | recoveredValue90);
            int recoveredValue92 = (recoveredValue68 < 0.0F ? -1 : recoveredValue68 == 0.0F ? 0 : 1);
            int recoveredValue100;
            joinrecoveredValue93: {
      if (recoveredValue92 >= 0) {
               int recoveredValue94 = (recoveredValue68 > 255.0F ? 1 : recoveredValue68 == 255.0F ? 0 : -1);
               if (recoveredValue94 <= 0) {
                  float recoveredValue95 = (recoveredValue68 + 0.5F);
                  int recoveredValue96 = (int)(recoveredValue95);
                  recoveredValue100 = (int)(recoveredValue96);
                  break joinrecoveredValue93;
               } else {
                  recoveredValue100 = (int)(255);
                  break joinrecoveredValue93;
               }
            } else {
               recoveredValue100 = (int)(0);
               break joinrecoveredValue93;
            }
            }
            int recoveredValue101 = (255 & recoveredValue100);
            int recoveredValue102 = (recoveredValue91 | recoveredValue101);
            int recoveredValue103 = recoveredValue17 + (1);
            recoveredValue10[recoveredValue17] = recoveredValue102;
            int recoveredValue104 = (int)(recoveredValue103);
            int recoveredValue105 = (int)(recoveredValue103);
            recoveredValue17 = recoveredValue104;
            recoveredValue18 = recoveredValue105;
            continue looprecoveredValue19;
         }
      }
   }

   private static void spr_u2504__u00A9__uFEFF__u2014_(java.awt.image.WritableRaster arg0) {
      int recoveredValue0 = ((java.awt.image.WritableRaster)(arg0)).getHeight();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.awt.image.WritableRaster)(arg0)).getWidth();
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (recoveredValue2 * 4);
      int recoveredValue5 = recoveredValue4;
      int[] recoveredValue6 = new int[recoveredValue4];
      int[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = 0;
      int recoveredValue9 = (int)(recoveredValue8);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= recoveredValue1) {
            return;
         } else {
            int[] recoveredValue12 = ((java.awt.image.WritableRaster)(arg0)).getPixels((int)(0), (int)(recoveredValue9), (int)(recoveredValue3), (int)(1), (int[])(recoveredValue7));
            int recoveredValue13 = 0;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = (int)(recoveredValue13);
            looprecoveredValue16: while (true) {
               if (recoveredValue15 >= recoveredValue5) {
                  int recoveredValue17 = recoveredValue9 + (1);
                  ((java.awt.image.WritableRaster)(arg0)).setPixels((int)(0), (int)(recoveredValue9), (int)(recoveredValue3), (int)(1), (int[])(recoveredValue7));
                  int recoveredValue18 = (int)(recoveredValue17);
                  int recoveredValue19 = (int)(recoveredValue17);
                  recoveredValue9 = recoveredValue18;
                  recoveredValue10 = recoveredValue19;
                  continue looprecoveredValue11;
               } else {
                  int recoveredValue20 = recoveredValue7[recoveredValue14];
                  int recoveredValue21 = (255 - recoveredValue20);
                  int recoveredValue22 = recoveredValue14 + (1);
                  recoveredValue7[recoveredValue14] = recoveredValue21;
                  int recoveredValue23 = (int)(recoveredValue22);
                  int recoveredValue24 = (int)(recoveredValue22);
                  recoveredValue14 = recoveredValue23;
                  recoveredValue15 = recoveredValue24;
                  continue looprecoveredValue16;
               }
            }
         }
      }
   }

   private static void spr_u2247__u00A9__uFEFF__u2014_(java.awt.image.WritableRaster arg0) {
      int recoveredValue0 = ((java.awt.image.WritableRaster)(arg0)).getHeight();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.awt.image.WritableRaster)(arg0)).getWidth();
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (recoveredValue2 * 4);
      int recoveredValue5 = recoveredValue4;
      int[] recoveredValue6 = new int[recoveredValue4];
      int[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = 0;
      int recoveredValue9 = (int)(recoveredValue8);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= recoveredValue1) {
            return;
         } else {
            int[] recoveredValue12 = ((java.awt.image.WritableRaster)(arg0)).getPixels((int)(0), (int)(recoveredValue9), (int)(recoveredValue3), (int)(1), (int[])(recoveredValue7));
            int recoveredValue13 = 0;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = (int)(recoveredValue13);
            looprecoveredValue16: while (true) {
               if (recoveredValue15 >= recoveredValue5) {
                  int recoveredValue17 = recoveredValue9 + (1);
                  ((java.awt.image.WritableRaster)(arg0)).setPixels((int)(0), (int)(recoveredValue9), (int)(recoveredValue3), (int)(1), (int[])(recoveredValue7));
                  int recoveredValue18 = (int)(recoveredValue17);
                  int recoveredValue19 = (int)(recoveredValue17);
                  recoveredValue9 = recoveredValue18;
                  recoveredValue10 = recoveredValue19;
                  continue looprecoveredValue11;
               } else {
                  int recoveredValue20 = recoveredValue7[recoveredValue14];
                  int recoveredValue21 = recoveredValue20;
                  int recoveredValue22 = (recoveredValue14 + 1);
                  int recoveredValue23 = recoveredValue7[recoveredValue22];
                  int recoveredValue24 = recoveredValue23;
                  int recoveredValue25 = (recoveredValue14 + 2);
                  int recoveredValue26 = recoveredValue7[recoveredValue25];
                  int recoveredValue27 = recoveredValue26;
                  double recoveredValue28 = (double)(recoveredValue21);
                  double recoveredValue29 = (double)(recoveredValue27);
                  double recoveredValue30 = (1.402D * recoveredValue29);
                  double recoveredValue31 = (recoveredValue28 + recoveredValue30);
                  double recoveredValue32 = (recoveredValue31 - 178.956D);
                  int recoveredValue33 = (int)(recoveredValue32);
                  int recoveredValue34 = recoveredValue33;
                  double recoveredValue35 = (double)(recoveredValue21);
                  double recoveredValue36 = (double)(recoveredValue24);
                  double recoveredValue37 = (0.34414D * recoveredValue36);
                  double recoveredValue38 = (recoveredValue35 - recoveredValue37);
                  double recoveredValue39 = (double)(recoveredValue27);
                  double recoveredValue40 = (0.71414D * recoveredValue39);
                  double recoveredValue41 = (recoveredValue38 - recoveredValue40);
                  double recoveredValue42 = (recoveredValue41 + 135.95984D);
                  int recoveredValue43 = (int)(recoveredValue42);
                  int recoveredValue44 = recoveredValue43;
                  double recoveredValue45 = (double)(recoveredValue21);
                  double recoveredValue46 = (double)(recoveredValue24);
                  double recoveredValue47 = (1.772D * recoveredValue46);
                  double recoveredValue48 = (recoveredValue45 + recoveredValue47);
                  double recoveredValue49 = (recoveredValue48 - 226.316D);
                  int recoveredValue50 = (int)(recoveredValue49);
                  int recoveredValue51 = recoveredValue50;
                  int recoveredValue61;
                  joinrecoveredValue52: {
            if (recoveredValue34 >= 0) {
                     int recoveredValue57;
                     joinrecoveredValue53: {
               if (recoveredValue34 <= 255) {
                        recoveredValue57 = (int)(recoveredValue34);
                        break joinrecoveredValue53;
                     } else {
                        int recoveredValue55 = 255;
                        recoveredValue57 = (int)(recoveredValue55);
                        break joinrecoveredValue53;
                     }
                     }
                     recoveredValue61 = (int)(recoveredValue57);
                     break joinrecoveredValue52;
                  } else {
                     int recoveredValue59 = 0;
                     recoveredValue61 = (int)(recoveredValue59);
                     break joinrecoveredValue52;
                  }
                  }
                  int recoveredValue71;
                  joinrecoveredValue62: {
            if (recoveredValue44 >= 0) {
                     int recoveredValue67;
                     joinrecoveredValue63: {
               if (recoveredValue44 <= 255) {
                        recoveredValue67 = (int)(recoveredValue44);
                        break joinrecoveredValue63;
                     } else {
                        int recoveredValue65 = 255;
                        recoveredValue67 = (int)(recoveredValue65);
                        break joinrecoveredValue63;
                     }
                     }
                     recoveredValue71 = (int)(recoveredValue67);
                     break joinrecoveredValue62;
                  } else {
                     int recoveredValue69 = 0;
                     recoveredValue71 = (int)(recoveredValue69);
                     break joinrecoveredValue62;
                  }
                  }
                  int recoveredValue81;
                  joinrecoveredValue72: {
            if (recoveredValue51 >= 0) {
                     int recoveredValue77;
                     joinrecoveredValue73: {
               if (recoveredValue51 <= 255) {
                        recoveredValue77 = (int)(recoveredValue51);
                        break joinrecoveredValue73;
                     } else {
                        int recoveredValue75 = 255;
                        recoveredValue77 = (int)(recoveredValue75);
                        break joinrecoveredValue73;
                     }
                     }
                     recoveredValue81 = (int)(recoveredValue77);
                     break joinrecoveredValue72;
                  } else {
                     int recoveredValue79 = 0;
                     recoveredValue81 = (int)(recoveredValue79);
                     break joinrecoveredValue72;
                  }
                  }
                  int recoveredValue82 = (255 - recoveredValue61);
                  recoveredValue7[recoveredValue14] = recoveredValue82;
                  int recoveredValue83 = (recoveredValue14 + 1);
                  int recoveredValue84 = (255 - recoveredValue71);
                  recoveredValue7[recoveredValue83] = recoveredValue84;
                  int recoveredValue85 = (recoveredValue14 + 2);
                  int recoveredValue86 = (255 - recoveredValue81);
                  int recoveredValue87 = recoveredValue14 + (4);
                  recoveredValue7[recoveredValue85] = recoveredValue86;
                  int recoveredValue88 = (int)(recoveredValue87);
                  int recoveredValue89 = (int)(recoveredValue87);
                  recoveredValue14 = recoveredValue88;
                  recoveredValue15 = recoveredValue89;
                  continue looprecoveredValue16;
               }
            }
         }
      }
   }

   private java.awt.image.BufferedImage spr_u2508__u00AC__uFEFF__u2014_(java.io.InputStream arg0, java.awt.color.ICC_Profile arg1, com.spire.presentation.packages.sprylea arg2) throws java.io.IOException {
      java.awt.image.BufferedImage recoveredValue0 = this.spr_u258C__u00AC__uFEFF__u2014_((java.io.InputStream)(arg0), (java.awt.color.ICC_Profile)(arg1), (com.spire.presentation.packages.sprylea)(arg2), (boolean)(((1 & 1) != 0)));
      return (java.awt.image.BufferedImage)(recoveredValue0);
   }

   private static java.awt.image.BufferedImage spr_u2517__u00AC__uFEFF__u2014_(java.awt.image.Raster arg0, java.awt.color.ICC_Profile arg1) {
      int recoveredValue0 = ((java.awt.image.Raster)(arg0)).getWidth();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.awt.image.Raster)(arg0)).getHeight();
      int recoveredValue3 = recoveredValue2;
      java.lang.Object recoveredValue4 = null;
      if (!(null == null)) {
         java.awt.color.ICC_ColorSpace recoveredValue6 = new java.awt.color.ICC_ColorSpace((java.awt.color.ICC_Profile)((java.awt.color.ICC_Profile)(recoveredValue4)));
         java.awt.color.ICC_ColorSpace recoveredValue7 = recoveredValue6;
         java.awt.image.BufferedImage recoveredValue9 = new java.awt.image.BufferedImage((int)(recoveredValue1), (int)(recoveredValue3), (int)(1));
         java.awt.image.BufferedImage recoveredValue10 = recoveredValue9;
         java.awt.image.WritableRaster recoveredValue11 = ((java.awt.image.BufferedImage)(recoveredValue9)).getRaster();
         java.awt.image.WritableRaster recoveredValue12 = recoveredValue11;
         java.awt.image.ColorModel recoveredValue13 = ((java.awt.image.BufferedImage)(recoveredValue9)).getColorModel();
         java.awt.color.ColorSpace recoveredValue14 = ((java.awt.image.ColorModel)(recoveredValue13)).getColorSpace();
         java.awt.color.ColorSpace recoveredValue15 = recoveredValue14;
         java.awt.image.ColorConvertOp recoveredValue17 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue7), (java.awt.color.ColorSpace)(recoveredValue15), (java.awt.RenderingHints)(null));
         java.awt.image.ColorConvertOp recoveredValue18 = recoveredValue17;
         java.awt.image.WritableRaster recoveredValue19 = ((java.awt.image.ColorConvertOp)(recoveredValue17)).filter((java.awt.image.Raster)(arg0), (java.awt.image.WritableRaster)(recoveredValue12));
         return (java.awt.image.BufferedImage)(recoveredValue9);
      }
      int recoveredValue20 = (recoveredValue1 * recoveredValue3);
      int[] recoveredValue21 = new int[recoveredValue20];
      int[] recoveredValue22 = recoveredValue21;
      int[][] recoveredValue23 = com.spire.presentation.packages.sprlcea.spr_u250A__u00AC__uFEFF__u2014_((java.awt.image.Raster)(arg0), (int)(recoveredValue1), (int)(recoveredValue3));
      int[][] recoveredValue24 = recoveredValue23;
      int recoveredValue25 = 0;
      int[] recoveredValue26 = recoveredValue24[0];
      int recoveredValue27 = recoveredValue26.length;
      int recoveredValue28 = recoveredValue27;
      int recoveredValue29 = (int)(recoveredValue25);
      int recoveredValue30 = (int)(recoveredValue25);
      looprecoveredValue31: while (true) {
         if (recoveredValue30 >= recoveredValue28) {
            java.awt.image.DataBufferInt recoveredValue34 = new java.awt.image.DataBufferInt((int[])(recoveredValue22), (int)((recoveredValue22.length)));
            int[] recoveredValue35 = new int[4];
            recoveredValue35[0] = 16711680;
            recoveredValue35[1] = 65280;
            recoveredValue35[2] = 255;
            recoveredValue35[3] = -16777216;
            java.awt.image.WritableRaster recoveredValue36 = java.awt.image.Raster.createPackedRaster((java.awt.image.DataBuffer)(recoveredValue34), (int)(recoveredValue1), (int)(recoveredValue3), (int)(recoveredValue1), (int[])(recoveredValue35), (java.awt.Point)(null));
            java.awt.image.WritableRaster recoveredValue37 = recoveredValue36;
            java.awt.image.DirectColorModel recoveredValue40 = new java.awt.image.DirectColorModel((java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1000)))), (int)(32), (int)(16711680), (int)(65280), (int)(255), (int)(-16777216), (boolean)(((0 & 1) != 0)), (int)(3));
            java.awt.image.DirectColorModel recoveredValue41 = recoveredValue40;
            java.awt.image.BufferedImage recoveredValue44 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)(recoveredValue41), (java.awt.image.WritableRaster)(((java.awt.image.WritableRaster)((java.lang.Object)(recoveredValue37)))), (boolean)(((1 & 1) != 0)), (java.util.Hashtable)(null));
            java.awt.image.BufferedImage recoveredValue45 = recoveredValue44;
            return (java.awt.image.BufferedImage)(recoveredValue44);
         } else {
            int[] recoveredValue46 = recoveredValue24[3];
            int recoveredValue47 = recoveredValue46[recoveredValue29];
            int recoveredValue48 = (recoveredValue47 << 24);
            int[] recoveredValue49 = recoveredValue24[0];
            int recoveredValue50 = recoveredValue49[recoveredValue29];
            int recoveredValue51 = (recoveredValue50 << 16);
            int recoveredValue52 = (recoveredValue48 | recoveredValue51);
            int[] recoveredValue53 = recoveredValue24[1];
            int recoveredValue54 = recoveredValue53[recoveredValue29];
            int recoveredValue55 = (recoveredValue54 << 8);
            int recoveredValue56 = (recoveredValue52 | recoveredValue55);
            int[] recoveredValue57 = recoveredValue24[2];
            int recoveredValue58 = recoveredValue57[recoveredValue29];
            int recoveredValue59 = (recoveredValue56 | recoveredValue58);
            int recoveredValue60 = recoveredValue29 + (1);
            recoveredValue22[recoveredValue29] = recoveredValue59;
            int recoveredValue61 = (int)(recoveredValue60);
            int recoveredValue62 = (int)(recoveredValue60);
            recoveredValue29 = recoveredValue61;
            recoveredValue30 = recoveredValue62;
            continue looprecoveredValue31;
         }
      }
   }

   private static void spr_u2503__u2021_(int arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = (arg0 >> 24);
      byte recoveredValue1 = (byte)(recoveredValue0);
      arg1[arg2] = recoveredValue1;
      int recoveredValue2 = (arg2 + 1);
      int recoveredValue3 = (arg0 >> 16);
      byte recoveredValue4 = (byte)(recoveredValue3);
      arg1[recoveredValue2] = recoveredValue4;
      int recoveredValue5 = (arg2 + 2);
      int recoveredValue6 = (arg0 >> 8);
      byte recoveredValue7 = (byte)(recoveredValue6);
      arg1[recoveredValue5] = recoveredValue7;
      int recoveredValue8 = (arg2 + 3);
      byte recoveredValue9 = (byte)(arg0);
      arg1[recoveredValue8] = recoveredValue9;
      return;
   }

   private static java.awt.image.WritableRaster spr_u2550__u00AC__uFEFF__u2014_(java.awt.image.WritableRaster arg0) {
      int recoveredValue0 = ((java.awt.image.WritableRaster)(arg0)).getHeight();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.awt.image.WritableRaster)(arg0)).getWidth();
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (recoveredValue2 * 4);
      int recoveredValue5 = recoveredValue4;
      int[] recoveredValue6 = new int[recoveredValue4];
      int[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = 0;
      int recoveredValue9 = (int)(recoveredValue8);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= recoveredValue1) {
            return (java.awt.image.WritableRaster)(arg0);
         } else {
            int[] recoveredValue12 = ((java.awt.image.WritableRaster)(arg0)).getPixels((int)(0), (int)(recoveredValue9), (int)(recoveredValue3), (int)(1), (int[])(recoveredValue7));
            int recoveredValue13 = 0;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = (int)(recoveredValue13);
            looprecoveredValue16: while (true) {
               if (recoveredValue15 >= recoveredValue5) {
                  int recoveredValue17 = recoveredValue9 + (1);
                  ((java.awt.image.WritableRaster)(arg0)).setPixels((int)(0), (int)(recoveredValue9), (int)(recoveredValue3), (int)(1), (int[])(recoveredValue7));
                  int recoveredValue18 = (int)(recoveredValue17);
                  int recoveredValue19 = (int)(recoveredValue17);
                  recoveredValue9 = recoveredValue18;
                  recoveredValue10 = recoveredValue19;
                  continue looprecoveredValue11;
               } else {
                  int recoveredValue20 = recoveredValue7[recoveredValue14];
                  int recoveredValue21 = recoveredValue20;
                  int recoveredValue22 = (recoveredValue14 + 1);
                  int recoveredValue23 = recoveredValue7[recoveredValue22];
                  int recoveredValue24 = recoveredValue23;
                  int recoveredValue25 = (recoveredValue14 + 2);
                  int recoveredValue26 = recoveredValue7[recoveredValue25];
                  int recoveredValue27 = recoveredValue26;
                  double recoveredValue28 = (double)(recoveredValue21);
                  double recoveredValue29 = (double)(recoveredValue27);
                  double recoveredValue30 = (1.402D * recoveredValue29);
                  double recoveredValue31 = (recoveredValue28 + recoveredValue30);
                  double recoveredValue32 = (recoveredValue31 - 178.956D);
                  int recoveredValue33 = (int)(recoveredValue32);
                  int recoveredValue34 = recoveredValue33;
                  double recoveredValue35 = (double)(recoveredValue21);
                  double recoveredValue36 = (double)(recoveredValue24);
                  double recoveredValue37 = (0.34414D * recoveredValue36);
                  double recoveredValue38 = (recoveredValue35 - recoveredValue37);
                  double recoveredValue39 = (double)(recoveredValue27);
                  double recoveredValue40 = (0.71414D * recoveredValue39);
                  double recoveredValue41 = (recoveredValue38 - recoveredValue40);
                  double recoveredValue42 = (recoveredValue41 + 135.95984D);
                  int recoveredValue43 = (int)(recoveredValue42);
                  int recoveredValue44 = recoveredValue43;
                  double recoveredValue45 = (double)(recoveredValue21);
                  double recoveredValue46 = (double)(recoveredValue24);
                  double recoveredValue47 = (1.772D * recoveredValue46);
                  double recoveredValue48 = (recoveredValue45 + recoveredValue47);
                  double recoveredValue49 = (recoveredValue48 - 226.316D);
                  int recoveredValue50 = (int)(recoveredValue49);
                  int recoveredValue51 = recoveredValue50;
                  int recoveredValue61;
                  joinrecoveredValue52: {
            if (recoveredValue34 >= 0) {
                     int recoveredValue57;
                     joinrecoveredValue53: {
               if (recoveredValue34 <= 255) {
                        recoveredValue57 = (int)(recoveredValue34);
                        break joinrecoveredValue53;
                     } else {
                        int recoveredValue55 = 255;
                        recoveredValue57 = (int)(recoveredValue55);
                        break joinrecoveredValue53;
                     }
                     }
                     recoveredValue61 = (int)(recoveredValue57);
                     break joinrecoveredValue52;
                  } else {
                     int recoveredValue59 = 0;
                     recoveredValue61 = (int)(recoveredValue59);
                     break joinrecoveredValue52;
                  }
                  }
                  int recoveredValue71;
                  joinrecoveredValue62: {
            if (recoveredValue44 >= 0) {
                     int recoveredValue67;
                     joinrecoveredValue63: {
               if (recoveredValue44 <= 255) {
                        recoveredValue67 = (int)(recoveredValue44);
                        break joinrecoveredValue63;
                     } else {
                        int recoveredValue65 = 255;
                        recoveredValue67 = (int)(recoveredValue65);
                        break joinrecoveredValue63;
                     }
                     }
                     recoveredValue71 = (int)(recoveredValue67);
                     break joinrecoveredValue62;
                  } else {
                     int recoveredValue69 = 0;
                     recoveredValue71 = (int)(recoveredValue69);
                     break joinrecoveredValue62;
                  }
                  }
                  int recoveredValue81;
                  joinrecoveredValue72: {
            if (recoveredValue51 >= 0) {
                     int recoveredValue77;
                     joinrecoveredValue73: {
               if (recoveredValue51 <= 255) {
                        recoveredValue77 = (int)(recoveredValue51);
                        break joinrecoveredValue73;
                     } else {
                        int recoveredValue75 = 255;
                        recoveredValue77 = (int)(recoveredValue75);
                        break joinrecoveredValue73;
                     }
                     }
                     recoveredValue81 = (int)(recoveredValue77);
                     break joinrecoveredValue72;
                  } else {
                     int recoveredValue79 = 0;
                     recoveredValue81 = (int)(recoveredValue79);
                     break joinrecoveredValue72;
                  }
                  }
                  int recoveredValue82 = (255 - recoveredValue61);
                  recoveredValue7[recoveredValue14] = recoveredValue82;
                  int recoveredValue83 = (recoveredValue14 + 1);
                  int recoveredValue84 = (255 - recoveredValue71);
                  recoveredValue7[recoveredValue83] = recoveredValue84;
                  int recoveredValue85 = (recoveredValue14 + 2);
                  int recoveredValue86 = (255 - recoveredValue81);
                  int recoveredValue87 = recoveredValue14 + (4);
                  recoveredValue7[recoveredValue85] = recoveredValue86;
                  int recoveredValue88 = (int)(recoveredValue87);
                  int recoveredValue89 = (int)(recoveredValue87);
                  recoveredValue14 = recoveredValue88;
                  recoveredValue15 = recoveredValue89;
                  continue looprecoveredValue16;
               }
            }
         }
      }
   }
   private static java.awt.image.Raster spr_u2546__u00AC__uFEFF__u2014_(java.awt.image.Raster arg0, int[][] arg1, int arg2, int arg3) {
      java.awt.image.WritableRaster recoveredValue0 = ((java.awt.image.Raster)(arg0)).createCompatibleWritableRaster();
      java.awt.image.WritableRaster recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = arg1[0];
      ((java.awt.image.WritableRaster)(recoveredValue1)).setSamples((int)(0), (int)(0), (int)(arg2), (int)(arg3), (int)(0), (int[])(recoveredValue2));
      int[] recoveredValue3 = arg1[1];
      ((java.awt.image.WritableRaster)(recoveredValue1)).setSamples((int)(0), (int)(0), (int)(arg2), (int)(arg3), (int)(1), (int[])(recoveredValue3));
      int[] recoveredValue4 = arg1[2];
      ((java.awt.image.WritableRaster)(recoveredValue1)).setSamples((int)(0), (int)(0), (int)(arg2), (int)(arg3), (int)(2), (int[])(recoveredValue4));
      int[] recoveredValue5 = arg1[3];
      ((java.awt.image.WritableRaster)(recoveredValue1)).setSamples((int)(0), (int)(0), (int)(arg2), (int)(arg3), (int)(3), (int[])(recoveredValue5));
      return (java.awt.image.Raster)(recoveredValue1);
   }

}
