package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource.PSpecified;

public class sprvhj extends sprcqj {
   private AlgorithmParameterSpec spr_u2018_;
   private spreoj spr_u2020_;
   private boolean spr_u2026_;
   private sprwn spr_u203C_cipher;
   private AlgorithmParameters spr_u203C_params;
   private boolean spr_u201D_;
   private final sprrr spr_u2031_ ;

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      String s1;
      if ((s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0004\u0007\n\u0013\u000f\u001e\u0005\u0010"))) {
         this.spr_u203C_cipher = new sprbbl();
      } else if (s1.equals(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0003z\u001b\b\u0018x\f}\u0001w\u000f"))) {
         this.spr_u203C_cipher = new sprgkl(new sprbbl());
      } else if (s1.equals(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u0004\u0004n|n}zz\u0007\n\u0013\u000f\u001e\u0005\u0010"))) {
         this.spr_u203C_cipher = new sprjcl(new sprbbl());
      } else if (s1.equals(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007x\ri\u001fp\u001cq\u0005}}x\u0006}\u0005~\u000e\b\u0018x\f}\u0001w\u000f"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("MD5", sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0010\rf"), new MGF1ParameterSpec("MD5"), PSpecified.DEFAULT)
         );
      } else if (s1.equals(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007x\ri\u0018x\f}\u0001w\u000f"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(OAEPParameterSpec.DEFAULT);
      } else if (s1.equals(
            sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0004\u0016\u000e\u0007\u001c\u001e\u001f\u001f\u0018\u001f\nf\n\u0019\u000f\u001a\f\u0011z\u0007\n\u0013\u000f\u001e\u0005\u0010"
            )
         )
         || s1.equals(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007x\ri\u001fp\u001cq\u001bq\t\u0014yx\u0006}\u0005~\u000e\b\u0018x\f}\u0001w\u000f"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(OAEPParameterSpec.DEFAULT);
      } else if (s1.equals(
            sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0004\u0016\u000e\u0007\u001c\u001e\u001f\u001f\u0018\u001f\neyc\n\u0019\u000f\u001a\f\u0011z\u0007\n\u0013\u000f\u001e\u0005\u0010"
            )
         )
         || s1.equals(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007x\ri\u001fp\u001cq\u001bq\t\u0014z\u000b|x\u0006}\u0005~\u000e\b\u0018x\f}\u0001w\u000f"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA-224", sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0010\rf"), new MGF1ParameterSpec("SHA-224"), PSpecified.DEFAULT)
         );
      } else if (s1.equals(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\t|\u0018n\u0001m\u0000j\u0000xz\f~x\u0006}\u0005~\u000e\b\u0018x\f}\u0001w\u000f"))
         || s1.equals(
            sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0018\n\u0012\u001b\u0000\u0002\u0003\u0003\u0004\u0003\u0016fe~a\n\u0019\u000f\u001a\f\u0011z\u0007\n\u0013\u000f\u001e\u0005\u0010"
            )
         )) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA-256", sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000f\u007fy"), MGF1ParameterSpec.SHA256, PSpecified.DEFAULT)
         );
      } else if (s1.equals(
            sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0004\u0016\u000e\u0007\u001c\u001e\u001f\u001f\u0018\u001f\ndsc\n\u0019\u000f\u001a\f\u0011z\u0007\n\u0013\u000f\u001e\u0005\u0010"
            )
         )
         || s1.equals(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007x\ri\u001fp\u001cq\u001bq\t\u0014{\u0001|x\u0006}\u0005~\u000e\b\u0018x\f}\u0001w\u000f"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA-384", sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0010\rf"), MGF1ParameterSpec.SHA384, PSpecified.DEFAULT)
         );
      } else if (s1.equals(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\t|\u0018n\u0001m\u0000j\u0000x}\bzx\u0006}\u0005~\u000e\b\u0018x\f}\u0001w\u000f"))
         || s1.equals(
            sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0018\n\u0012\u001b\u0000\u0002\u0003\u0003\u0004\u0003\u0016fbze\n\u0019\u000f\u001a\f\u0011z\u0007\n\u0013\u000f\u001e\u0005\u0010"
            )
         )) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA-512", sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000f\u007fy"), MGF1ParameterSpec.SHA512, PSpecified.DEFAULT)
         );
      } else if (s1.equals(
         sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0004\u0016\u000e\u0007\u001c\u001e\u001f\u001f\u0018\u001f\ndfeyc\n\u0019\u000f\u001a\f\u0011z\u0007\n\u0013\u000f\u001e\u0005\u0010"
         )
      )) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec(
               sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0000x{\u0014z\u000b|"),
               sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0010\rf"),
               new MGF1ParameterSpec(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0000x{\u0014z\u000b|")),
               PSpecified.DEFAULT
            )
         );
      } else if (s1.equals(
         sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0004\u0016\u000e\u0007\u001c\u001e\u001f\u001f\u0018\u001f\ndfe~a\n\u0019\u000f\u001a\f\u0011z\u0007\n\u0013\u000f\u001e\u0005\u0010"
         )
      )) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA3-256", sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000f\u007fy"), new MGF1ParameterSpec("SHA3-256"), PSpecified.DEFAULT)
         );
      } else if (s1.equals(
         sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0004\u0016\u000e\u0007\u001c\u001e\u001f\u001f\u0018\u001f\ndfdsc\n\u0019\u000f\u001a\f\u0011z\u0007\n\u0013\u000f\u001e\u0005\u0010"
         )
      )) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec(
               sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0000x{\u0014{\u0001|"),
               sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0010\rf"),
               new MGF1ParameterSpec(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0000x{\u0014{\u0001|")),
               PSpecified.DEFAULT
            )
         );
      } else if (s1.equals(
         sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0004\u0016\u000e\u0007\u001c\u001e\u001f\u001f\u0018\u001f\ndfbze\n\u0019\u000f\u001a\f\u0011z\u0007\n\u0013\u000f\u001e\u0005\u0010"
         )
      )) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec(
               sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0000x{\u0014}\bz"),
               sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0010\rf"),
               new MGF1ParameterSpec(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0000x{\u0014}\bz")),
               PSpecified.DEFAULT
            )
         );
      } else {
         throw new NoSuchPaddingException(
            new StringBuilder().insert(0, s).append(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\"%6=6\";*5'2k \"##w\u0019\u0004\ny")).toString()
         );
      }
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      String s1;
      if (!(s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0007w\r"))
         && !s1.equals(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\b\u0015"))) {
         if (s1.equals("1")) {
            this.spr_u201D_ = true;
            this.spr_u2026_ = false;
         } else if (s1.equals(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("z"))) {
            this.spr_u201D_ = false;
            this.spr_u2026_ = true;
         } else {
            throw new NoSuchAlgorithmException(new StringBuilder().insert(0, sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("4*9l#k$>';89#k:$3.w")).append(s).toString());
         }
      }
   }

   @Override
   public int engineGetBlockSize() {
      try {
         return this.spr_u203C_cipher.spr_u2507_/* $VF was: spr┇ */();
      } catch (NullPointerException nullpointerexception) {
         throw new IllegalStateException(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u001bxhz!I \\:\u0019&V<\u0019!W!M!X$P;\\,"));
      }
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      if (abyte != null) {
         this.spr_u2020_.write(abyte, i, j);
      }

      if (this.spr_u203C_cipher instanceof sprbbl) {
         if (this.spr_u2020_.size() > this.spr_u203C_cipher.spr_u2507_/* $VF was: spr┇ */() + 1) {
            throw new ArrayIndexOutOfBoundsException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("#$8k:>4#w/6?6k1$%k\u0005\u0018\u0016k5'8(<"));
         }
      } else if (this.spr_u2020_.size() > this.spr_u203C_cipher.spr_u2507_/* $VF was: spr┇ */()) {
         throw new ArrayIndexOutOfBoundsException(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("<V'\u0019%L+Qh])M)\u0019.V:\u0019\u001aj\t\u0019*U'Z#"));
      }

      return this.spr_uFE3C__u21A1_/* $VF was: spr︼↡ */();
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidKeyException(
            new StringBuilder().insert(0, sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012.2.<jw")).append(invalidalgorithmparameterexception.toString()).toString(),
            invalidalgorithmparameterexception
         );
      }
   }

   

   @Override
   public void engineInit(int arg0, java.security.Key arg1, java.security.spec.AlgorithmParameterSpec arg2, java.security.SecureRandom arg3) throws java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
      joinrecoveredValue0: {
if (arg2 == null) {
         
         break joinrecoveredValue0;
      } else {
         boolean recoveredValue2 = ((java.lang.Object)(arg2) instanceof javax.crypto.spec.OAEPParameterSpec);
         if ((recoveredValue2 ? 1 : 0) == 0) {
            java.security.InvalidAlgorithmParameterException recoveredValue13 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqnl.spr_u2156__u201C_((java.lang.String)(("L&R&V?WhI)K)T-M-KhM1I-\u0003h"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg2)).getClass()))).getName())))))).toString())));
            throw recoveredValue13;
         } else {
            
            break joinrecoveredValue0;
         }
      }
      }
      boolean recoveredValue15 = ((java.lang.Object)(arg1) instanceof java.security.interfaces.RSAPublicKey);
      com.spire.presentation.packages.sprkik recoveredValue47;
      joinrecoveredValue16: {
if ((recoveredValue15 ? 1 : 0) == 0) {
         boolean recoveredValue17 = ((java.lang.Object)(arg1) instanceof java.security.interfaces.RSAPrivateKey);
         if ((recoveredValue17 ? 1 : 0) == 0) {
            java.security.InvalidKeyException recoveredValue21 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.sprqnl.spr_u2156__u201C_((java.lang.String)(("L&R&V?WhR-@hM1I-\u00198X;J-]hM'\u0019\u001aj\t"))))));
            throw recoveredValue21;
         } else {
            boolean recoveredValue22 = ((com.spire.presentation.packages.sprvhj)(this)).spr_u2026_;
            joinrecoveredValue23: {
      if ((recoveredValue22 ? 1 : 0) == 0) {
               
               break joinrecoveredValue23;
            } else {
               if (!(arg0 != 1)) {
                  java.security.InvalidKeyException recoveredValue28 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(("&8/2kek%.&>>928w\u0019\u0004\n\u0007>5'>(\u001c.."))))));
                  throw recoveredValue28;
               }
               
               break joinrecoveredValue23;
            }
            }
            java.security.interfaces.RSAPrivateKey recoveredValue30 = (java.security.interfaces.RSAPrivateKey)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprkik recoveredValue31 = com.spire.presentation.packages.sprgij.spr_u25D1__u2031_((java.security.interfaces.RSAPrivateKey)(recoveredValue30));
            com.spire.presentation.packages.sprkik recoveredValue32 = recoveredValue31;
            recoveredValue47 = (com.spire.presentation.packages.sprkik)(recoveredValue32);
            break joinrecoveredValue16;
         }
      } else {
         boolean recoveredValue34 = ((com.spire.presentation.packages.sprvhj)(this)).spr_u201D_;
         if ((recoveredValue34 ? 1 : 0) == 0) {
            java.security.interfaces.RSAPublicKey recoveredValue35 = (java.security.interfaces.RSAPublicKey)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprkik recoveredValue36 = com.spire.presentation.packages.sprgij.spr_u233A__u2022_((java.security.interfaces.RSAPublicKey)(recoveredValue35));
            com.spire.presentation.packages.sprkik recoveredValue37 = recoveredValue36;
            recoveredValue47 = (com.spire.presentation.packages.sprkik)(recoveredValue37);
            break joinrecoveredValue16;
         } else {
            if (!(arg0 != 1)) {
               java.security.InvalidKeyException recoveredValue42 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.sprqnl.spr_u2156__u201C_((java.lang.String)(("%V,\\h\bhK-H=P:\\;\u0019\u001aj\ti:P>X<\\\u0003\\1"))))));
               throw recoveredValue42;
            }
            java.security.interfaces.RSAPublicKey recoveredValue43 = (java.security.interfaces.RSAPublicKey)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprkik recoveredValue44 = com.spire.presentation.packages.sprgij.spr_u233A__u2022_((java.security.interfaces.RSAPublicKey)(recoveredValue43));
            com.spire.presentation.packages.sprkik recoveredValue45 = recoveredValue44;
            recoveredValue47 = (com.spire.presentation.packages.sprkik)(recoveredValue45);
            break joinrecoveredValue16;
         }
      }
      }
      joinrecoveredValue48: {
if (arg2 == null) {
         
         break joinrecoveredValue48;
      } else {
         javax.crypto.spec.OAEPParameterSpec recoveredValue50 = (javax.crypto.spec.OAEPParameterSpec)((java.lang.Object)(arg2));
         javax.crypto.spec.OAEPParameterSpec recoveredValue51 = recoveredValue50;
         ((com.spire.presentation.packages.sprvhj)(this)).spr_u2018_ = arg2;
         java.lang.String recoveredValue52 = ((javax.crypto.spec.OAEPParameterSpec)(recoveredValue50)).getMGFAlgorithm();
         java.lang.String recoveredValue53 = "\u0006\u0010\rf";
         java.lang.String recoveredValue54 = com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(recoveredValue53));
         boolean recoveredValue55 = ((java.lang.String)(recoveredValue52)).equalsIgnoreCase((java.lang.String)(recoveredValue54));
         if ((recoveredValue55 ? 1 : 0) != 0) {
            java.security.spec.AlgorithmParameterSpec recoveredValue56 = ((javax.crypto.spec.OAEPParameterSpec)(recoveredValue51)).getMGFParameters();
            boolean recoveredValue57 = ((java.lang.Object)(recoveredValue56) instanceof java.security.spec.MGF1ParameterSpec);
            if (!((recoveredValue57 ? 1 : 0) != 0)) {
               java.security.InvalidAlgorithmParameterException recoveredValue61 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(("\"%<$ %w\u0006\u0010\rw;696&2?29$"))))));
               throw recoveredValue61;
            }
            java.lang.String recoveredValue62 = ((javax.crypto.spec.OAEPParameterSpec)(recoveredValue51)).getDigestAlgorithm();
            com.spire.presentation.packages.sprgf recoveredValue63 = com.spire.presentation.packages.sprtji.spr_u257B__u2022_((java.lang.String)(recoveredValue62));
            com.spire.presentation.packages.sprgf recoveredValue64 = recoveredValue63;
            if (!(recoveredValue63 != null)) {
               java.security.InvalidAlgorithmParameterException recoveredValue74 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqnl.spr_u2156__u201C_((java.lang.String)(("W'\u0019%X<Z \u0019'Wh]!^-J<\u0019)U/V:P<Q%\u0003h"))))))))).append((java.lang.String)((((javax.crypto.spec.OAEPParameterSpec)(recoveredValue51)).getDigestAlgorithm())))))).toString())));
               throw recoveredValue74;
            }
            java.security.spec.AlgorithmParameterSpec recoveredValue75 = ((javax.crypto.spec.OAEPParameterSpec)(recoveredValue51)).getMGFParameters();
            java.security.spec.MGF1ParameterSpec recoveredValue76 = (java.security.spec.MGF1ParameterSpec)((java.lang.Object)(recoveredValue75));
            java.security.spec.MGF1ParameterSpec recoveredValue77 = recoveredValue76;
            java.lang.String recoveredValue78 = ((java.security.spec.MGF1ParameterSpec)(recoveredValue76)).getDigestAlgorithm();
            com.spire.presentation.packages.sprgf recoveredValue79 = com.spire.presentation.packages.sprtji.spr_u257B__u2022_((java.lang.String)(recoveredValue78));
            com.spire.presentation.packages.sprgf recoveredValue80 = recoveredValue79;
            if (!(recoveredValue79 != null)) {
               java.security.InvalidAlgorithmParameterException recoveredValue90 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(("%8k:*#(?k8%w\u0006\u0010\rw/>,28#k6'0$%\"##:qw"))))))))).append((java.lang.String)((((java.security.spec.MGF1ParameterSpec)(recoveredValue77)).getDigestAlgorithm())))))).toString())));
               throw recoveredValue90;
            }
            com.spire.presentation.packages.sprjel recoveredValue97 = new com.spire.presentation.packages.sprjel((com.spire.presentation.packages.sprwn)((new com.spire.presentation.packages.sprbbl())), (com.spire.presentation.packages.sprgf)(recoveredValue64), (com.spire.presentation.packages.sprgf)(recoveredValue80), (byte[])((((javax.crypto.spec.PSource.PSpecified)(((javax.crypto.spec.PSource.PSpecified)((java.lang.Object)((((javax.crypto.spec.OAEPParameterSpec)(recoveredValue51)).getPSource())))))).getValue())));
            ((com.spire.presentation.packages.sprvhj)(this)).spr_u203C_cipher = recoveredValue97;
            
            break joinrecoveredValue48;
         } else {
            java.lang.String recoveredValue99 = ((javax.crypto.spec.OAEPParameterSpec)(recoveredValue51)).getMGFAlgorithm();
            com.spire.presentation.packages.sprlem recoveredValue100 = com.spire.presentation.packages.sprdl.spr_u21C6_;
            java.lang.String recoveredValue101 = ((com.spire.presentation.packages.sprlem)(recoveredValue100)).spr_u2539__u2018_();
            boolean recoveredValue102 = ((java.lang.String)(recoveredValue99)).equals((java.lang.Object)(recoveredValue101));
            if (!((recoveredValue102 ? 1 : 0) != 0)) {
               java.security.InvalidAlgorithmParameterException recoveredValue106 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprqnl.spr_u2156__u201C_((java.lang.String)(("L&R&V?WhT)J#\u0019/\\&\\:X<P'Wh_=W+M!V&\u0019;I-Z!_!\\,"))))));
               throw recoveredValue106;
            }
            java.security.spec.AlgorithmParameterSpec recoveredValue107 = ((javax.crypto.spec.OAEPParameterSpec)(recoveredValue51)).getMGFParameters();
            boolean recoveredValue108 = ((java.lang.Object)(recoveredValue107) instanceof java.security.spec.MGF1ParameterSpec);
            if (!((recoveredValue108 ? 1 : 0) != 0)) {
               java.security.InvalidAlgorithmParameterException recoveredValue112 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(("\"%<$ %w\u0006\u0010\rw;696&2?29$"))))));
               throw recoveredValue112;
            }
            java.lang.String recoveredValue113 = ((javax.crypto.spec.OAEPParameterSpec)(recoveredValue51)).getDigestAlgorithm();
            com.spire.presentation.packages.sprgf recoveredValue114 = com.spire.presentation.packages.sprtji.spr_u257B__u2022_((java.lang.String)(recoveredValue113));
            com.spire.presentation.packages.sprgf recoveredValue115 = recoveredValue114;
            if (!(recoveredValue114 != null)) {
               java.security.InvalidAlgorithmParameterException recoveredValue125 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqnl.spr_u2156__u201C_((java.lang.String)(("W'\u0019%X<Z \u0019'Wh]!^-J<\u0019)U/V:P<Q%\u0003h"))))))))).append((java.lang.String)((((javax.crypto.spec.OAEPParameterSpec)(recoveredValue51)).getDigestAlgorithm())))))).toString())));
               throw recoveredValue125;
            }
            java.security.spec.AlgorithmParameterSpec recoveredValue126 = ((javax.crypto.spec.OAEPParameterSpec)(recoveredValue51)).getMGFParameters();
            java.security.spec.MGF1ParameterSpec recoveredValue127 = (java.security.spec.MGF1ParameterSpec)((java.lang.Object)(recoveredValue126));
            java.security.spec.MGF1ParameterSpec recoveredValue128 = recoveredValue127;
            java.lang.String recoveredValue129 = ((java.security.spec.MGF1ParameterSpec)(recoveredValue127)).getDigestAlgorithm();
            com.spire.presentation.packages.sprgf recoveredValue130 = com.spire.presentation.packages.sprtji.spr_u257B__u2022_((java.lang.String)(recoveredValue129));
            com.spire.presentation.packages.sprgf recoveredValue131 = recoveredValue130;
            if (!(recoveredValue130 != null)) {
               java.security.InvalidAlgorithmParameterException recoveredValue141 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(("%8k:*#(?k8%w\u0006\u0010\rw/>,28#k6'0$%\"##:qw"))))))))).append((java.lang.String)((((java.security.spec.MGF1ParameterSpec)(recoveredValue128)).getDigestAlgorithm())))))).toString())));
               throw recoveredValue141;
            }
            com.spire.presentation.packages.sprjel recoveredValue148 = new com.spire.presentation.packages.sprjel((com.spire.presentation.packages.sprwn)((new com.spire.presentation.packages.sprbbl())), (com.spire.presentation.packages.sprgf)(recoveredValue115), (com.spire.presentation.packages.sprgf)(recoveredValue131), (byte[])((((javax.crypto.spec.PSource.PSpecified)(((javax.crypto.spec.PSource.PSpecified)((java.lang.Object)((((javax.crypto.spec.OAEPParameterSpec)(recoveredValue51)).getPSource())))))).getValue())));
            ((com.spire.presentation.packages.sprvhj)(this)).spr_u203C_cipher = recoveredValue148;
            
            break joinrecoveredValue48;
         }
      }
      }
      com.spire.presentation.packages.sprwn recoveredValue150 = ((com.spire.presentation.packages.sprvhj)(this)).spr_u203C_cipher;
      boolean recoveredValue151 = ((java.lang.Object)(recoveredValue150) instanceof com.spire.presentation.packages.sprbbl);
      java.lang.Object recoveredValue162;
      joinrecoveredValue152: {
if ((recoveredValue151 ? 1 : 0) != 0) {
         recoveredValue162 = (java.lang.Object)(recoveredValue47);
         break joinrecoveredValue152;
      } else {
         if (arg3 == null) {
            com.spire.presentation.packages.sprbgk recoveredValue156 = new com.spire.presentation.packages.sprbgk((com.spire.presentation.packages.sprbj)(recoveredValue47), (java.security.SecureRandom)((com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_())));
            com.spire.presentation.packages.sprbgk recoveredValue157 = recoveredValue156;
            recoveredValue162 = (java.lang.Object)(recoveredValue157);
            break joinrecoveredValue152;
         } else {
            com.spire.presentation.packages.sprbgk recoveredValue159 = new com.spire.presentation.packages.sprbgk((com.spire.presentation.packages.sprbj)(recoveredValue47), (java.security.SecureRandom)(arg3));
            com.spire.presentation.packages.sprbgk recoveredValue160 = recoveredValue159;
            recoveredValue162 = (java.lang.Object)(recoveredValue160);
            break joinrecoveredValue152;
         }
      }
      }
      com.spire.presentation.packages.spreoj recoveredValue163 = ((com.spire.presentation.packages.sprvhj)(this)).spr_u2020_;
      ((com.spire.presentation.packages.spreoj)(recoveredValue163)).reset();
      switch ((int)(arg0)) {
         case 1: case 3: {
         com.spire.presentation.packages.sprvhj recoveredValue164 = (com.spire.presentation.packages.sprvhj)(this);
         looprecoveredValue165: while (true) {
            if (!(0 != 0)) {
               com.spire.presentation.packages.sprwn recoveredValue166 = ((com.spire.presentation.packages.sprvhj)(recoveredValue164)).spr_u203C_cipher;
               ((com.spire.presentation.packages.sprwn)(recoveredValue166)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue162));
               return;
            }
            com.spire.presentation.packages.sprvhj recoveredValue167 = (com.spire.presentation.packages.sprvhj)(recoveredValue164);
            recoveredValue164 = recoveredValue167;
            continue looprecoveredValue165;
         }
         }
         case 2: case 4: {
         com.spire.presentation.packages.sprwn recoveredValue168 = ((com.spire.presentation.packages.sprvhj)(this)).spr_u203C_cipher;
         ((com.spire.presentation.packages.sprwn)(recoveredValue168)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue162));
         return;
         }
         default: {
         java.security.InvalidParameterException recoveredValue180 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(("\"%<%8<9k8;:$3.w"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprqnl.spr_u2156__u201C_((java.lang.String)(("\u00198X;J-]hM'\u0019\u001aj\t"))))))))).toString())));
         throw recoveredValue180;
         }
      }
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException {
      if (k + this.engineGetOutputSize(j) > abyte1.length) {
         throw new ShortBufferException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\"?'>#k5>1-29w?8$w8?$%?w-89w\"9;\"?y"));
      }

      if (abyte != null) {
         this.spr_u2020_.write(abyte, i, j);
      }

      if (this.spr_u203C_cipher instanceof sprbbl) {
         if (this.spr_u2020_.size() > this.spr_u203C_cipher.spr_u2507_/* $VF was: spr┇ */() + 1) {
            throw new ArrayIndexOutOfBoundsException(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("<V'\u0019%L+Qh])M)\u0019.V:\u0019\u001aj\t\u0019*U'Z#"));
         }
      } else if (this.spr_u2020_.size() > this.spr_u203C_cipher.spr_u2507_/* $VF was: spr┇ */()) {
         throw new ArrayIndexOutOfBoundsException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("#$8k:>4#w/6?6k1$%k\u0005\u0018\u0016k5'8(<"));
      }

      byte[] abyte2 = this.spr_uFE3C__u21A1_/* $VF was: spr︼↡ */();

      int l;
      for (int i1 = l = 0; i1 != abyte2.length; i1 = l) {
         int j1 = k + l;
         byte b0 = abyte2[l];
         l++;
         abyte1[j1] = b0;
      }

      return abyte2.length;
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      this.spr_u2020_.write(abyte, i, j);
      if (this.spr_u203C_cipher instanceof sprbbl) {
         if (this.spr_u2020_.size() > this.spr_u203C_cipher.spr_u2507_/* $VF was: spr┇ */() + 1) {
            throw new ArrayIndexOutOfBoundsException(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("<V'\u0019%L+Qh])M)\u0019.V:\u0019\u001aj\t\u0019*U'Z#"));
         }
      } else if (this.spr_u2020_.size() > this.spr_u203C_cipher.spr_u2507_/* $VF was: spr┇ */()) {
         throw new ArrayIndexOutOfBoundsException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("#$8k:>4#w/6?6k1$%k\u0005\u0018\u0016k5'8(<"));
      }

      return null;
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      this.spr_u2020_.write(abyte, i, j);
      if (this.spr_u203C_cipher instanceof sprbbl) {
         if (this.spr_u2020_.size() > this.spr_u203C_cipher.spr_u2507_/* $VF was: spr┇ */() + 1) {
            throw new ArrayIndexOutOfBoundsException(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("<V'\u0019%L+Qh])M)\u0019.V:\u0019\u001aj\t\u0019*U'Z#"));
         }
      } else if (this.spr_u2020_.size() > this.spr_u203C_cipher.spr_u2507_/* $VF was: spr┇ */()) {
         throw new ArrayIndexOutOfBoundsException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("#$8k:>4#w/6?6k1$%k\u0005\u0018\u0016k5'8(<"));
      }

      return 0;
   }

   

   @Override
   public int engineGetKeySize(Key key) {
      if (key instanceof RSAPrivateKey) {
         RSAPrivateKey rsaprivatekey;
         return (rsaprivatekey = (RSAPrivateKey)key).getModulus().bitLength();
      } else if (key instanceof RSAPublicKey) {
         RSAPublicKey rsapublickey;
         return (rsapublickey = (RSAPublicKey)key).getModulus().bitLength();
      } else {
         throw new IllegalArgumentException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("9$#k6%w\u0019\u0004\nw 22v"));
      }
   }

   

   @Override
   public int engineGetOutputSize(int i) {
      try {
         return this.spr_u203C_cipher.spr_u2502_/* $VF was: spr│ */();
      } catch (NullPointerException nullpointerexception) {
         throw new IllegalStateException(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u001bxhz!I \\:\u0019&V<\u0019!W!M!X$P;\\,"));
      }
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprvhj sprvhj;
      if (this.spr_u203C_params == null && this.spr_u2018_ != null) {
         try {
            this.spr_u203C_params = this.spr_u2031_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0016\u000e\u0007"));
            this.spr_u203C_params.init(this.spr_u2018_);
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }

         sprvhj = this;
      } else {
         sprvhj = this;
      }

      return sprvhj.spr_u203C_params;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      sprvhj sprvhj;
      if (algorithmparameters != null) {
         try {
            algorithmparameterspec = algorithmparameters.getParameterSpec(OAEPParameterSpec.class);
         } catch (InvalidParameterSpecException invalidparameterspecexception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("+X&W'MhK-Z'^&P;\\hI)K)T-M-K;\u0003h"))
                  .append(invalidparameterspecexception.toString())
                  .toString(),
               invalidparameterspecexception
            );
         }

         sprvhj = this;
      } else {
         sprvhj = this;
      }

      sprvhj.spr_u203C_params = algorithmparameters;
      this.engineInit(i, key, algorithmparameterspec, securerandom);
   }


   private void spr_u2242__u2022_(javax.crypto.spec.OAEPParameterSpec arg0) throws javax.crypto.NoSuchPaddingException {
      java.security.spec.AlgorithmParameterSpec recoveredValue0 = ((javax.crypto.spec.OAEPParameterSpec)(arg0)).getMGFParameters();
      java.security.spec.MGF1ParameterSpec recoveredValue1 = (java.security.spec.MGF1ParameterSpec)((java.lang.Object)(recoveredValue0));
      java.security.spec.MGF1ParameterSpec recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = ((java.security.spec.MGF1ParameterSpec)(recoveredValue1)).getDigestAlgorithm();
      com.spire.presentation.packages.sprgf recoveredValue4 = com.spire.presentation.packages.sprtji.spr_u257B__u2022_((java.lang.String)(recoveredValue3));
      com.spire.presentation.packages.sprgf recoveredValue5 = recoveredValue4;
      if (!(recoveredValue4 != null)) {
         javax.crypto.NoSuchPaddingException recoveredValue15 = new javax.crypto.NoSuchPaddingException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqnl.spr_u2156__u201C_((java.lang.String)(("&VhT)M+QhV&\u0019\u0007x\rihZ'W;M:L+M'Kh_'Kh]!^-J<\u0019)U/V:P<Q%\u0003h"))))))))).append((java.lang.String)((((java.security.spec.MGF1ParameterSpec)(recoveredValue2)).getDigestAlgorithm())))))).toString())));
         throw recoveredValue15;
      }
      com.spire.presentation.packages.sprjel recoveredValue22 = new com.spire.presentation.packages.sprjel((com.spire.presentation.packages.sprwn)((new com.spire.presentation.packages.sprbbl())), (com.spire.presentation.packages.sprgf)(recoveredValue5), (byte[])((((javax.crypto.spec.PSource.PSpecified)(((javax.crypto.spec.PSource.PSpecified)((java.lang.Object)((((javax.crypto.spec.OAEPParameterSpec)(arg0)).getPSource())))))).getValue())));
      ((com.spire.presentation.packages.sprvhj)(this)).spr_u203C_cipher = recoveredValue22;
      ((com.spire.presentation.packages.sprvhj)(this)).spr_u2018_ = arg0;
      return;
   }

   private byte[] spr_uFE3C__u21A1_() throws javax.crypto.BadPaddingException {
      byte[] recoveredValue23;
      tryExitrecoveredValue0: {
try {
         com.spire.presentation.packages.sprwn recoveredValue1 = ((com.spire.presentation.packages.sprvhj)(this)).spr_u203C_cipher;
         com.spire.presentation.packages.spreoj recoveredValue2 = ((com.spire.presentation.packages.sprvhj)(this)).spr_u2020_;
         byte[] recoveredValue3 = ((com.spire.presentation.packages.spreoj)(recoveredValue2)).spr_u322B__u20E1__u232C_();
         com.spire.presentation.packages.spreoj recoveredValue4 = ((com.spire.presentation.packages.sprvhj)(this)).spr_u2020_;
         int recoveredValue5 = ((com.spire.presentation.packages.spreoj)(recoveredValue4)).size();
         byte[] recoveredValue6 = ((com.spire.presentation.packages.sprwn)(recoveredValue1)).spr_u250A_((byte[])(recoveredValue3), (int)(0), (int)(recoveredValue5));
         byte[] recoveredValue7 = recoveredValue6;
         recoveredValue23 = (byte[])(recoveredValue7);
         break tryExitrecoveredValue0;
      } catch (com.spire.presentation.packages.sprull recoveredValue9) {
         try {
            com.spire.presentation.packages.sprazh recoveredValue13 = new com.spire.presentation.packages.sprazh((java.lang.String)((com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(("\"%6);.w?8k3.49.;#k5'8(<"))))), (java.lang.Throwable)(recoveredValue9));
            throw recoveredValue13;
         } catch (java.lang.Throwable recoveredValue14) {
            com.spire.presentation.packages.spreoj recoveredValue15 = ((com.spire.presentation.packages.sprvhj)(this)).spr_u2020_;
            ((com.spire.presentation.packages.spreoj)(recoveredValue15)).spr_u2510__u232C_();
            throw recoveredValue14;
         }
      } catch (java.lang.ArrayIndexOutOfBoundsException recoveredValue16) {
         com.spire.presentation.packages.sprazh recoveredValue20 = new com.spire.presentation.packages.sprazh((java.lang.String)((com.spire.presentation.packages.sprqnl.spr_u2156__u201C_((java.lang.String)(("=W)[$\\hM'\u0019,\\+K1I<\u0019*U'Z#"))))), (java.lang.Throwable)(recoveredValue16));
         throw recoveredValue20;
      } catch (java.lang.Throwable recoveredValue21) {
         com.spire.presentation.packages.spreoj recoveredValue22 = ((com.spire.presentation.packages.sprvhj)(this)).spr_u2020_;
         ((com.spire.presentation.packages.spreoj)(recoveredValue22)).spr_u2510__u232C_();
         throw recoveredValue21;
      }
      }
      com.spire.presentation.packages.spreoj recoveredValue24 = ((com.spire.presentation.packages.sprvhj)(this)).spr_u2020_;
      ((com.spire.presentation.packages.spreoj)(recoveredValue24)).spr_u2510__u232C_();
      return (byte[])(recoveredValue23);
   }


   public sprvhj(javax.crypto.spec.OAEPParameterSpec arg0) {
      super();
      com.spire.presentation.packages.sprdki recoveredValue1 = new com.spire.presentation.packages.sprdki();
      this.spr_u2031_ = recoveredValue1;
      this.spr_u2026_ = ((0 & 1) != 0);
      this.spr_u201D_ = ((0 & 1) != 0);
      com.spire.presentation.packages.spreoj recoveredValue3 = new com.spire.presentation.packages.spreoj();
      this.spr_u2020_ = recoveredValue3;
      try {
         this.spr_u2242__u2022_((javax.crypto.spec.OAEPParameterSpec)(arg0));
         return;
      } catch (javax.crypto.NoSuchPaddingException recoveredValue4) {
         java.lang.IllegalArgumentException recoveredValue7 = new java.lang.IllegalArgumentException((java.lang.String)((((javax.crypto.NoSuchPaddingException)(recoveredValue4)).getMessage())));
         throw recoveredValue7;
      }
   }

   public sprvhj(boolean arg0, boolean arg1, com.spire.presentation.packages.sprwn arg2) {
      super();
      com.spire.presentation.packages.sprdki recoveredValue1 = new com.spire.presentation.packages.sprdki();
      this.spr_u2031_ = recoveredValue1;
      this.spr_u2026_ = ((0 & 1) != 0);
      this.spr_u201D_ = ((0 & 1) != 0);
      com.spire.presentation.packages.spreoj recoveredValue3 = new com.spire.presentation.packages.spreoj();
      this.spr_u2020_ = recoveredValue3;
      this.spr_u2026_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u203C_cipher = arg2;
      return;
   }

   public sprvhj(com.spire.presentation.packages.sprwn arg0) {
      super();
      com.spire.presentation.packages.sprdki recoveredValue1 = new com.spire.presentation.packages.sprdki();
      this.spr_u2031_ = recoveredValue1;
      this.spr_u2026_ = ((0 & 1) != 0);
      this.spr_u201D_ = ((0 & 1) != 0);
      com.spire.presentation.packages.spreoj recoveredValue3 = new com.spire.presentation.packages.spreoj();
      this.spr_u2020_ = recoveredValue3;
      this.spr_u203C_cipher = arg0;
      return;
   }
}
