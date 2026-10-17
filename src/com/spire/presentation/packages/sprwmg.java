package com.spire.presentation.packages;


import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdl;
import com.spire.presentation.packages.sprdrm;
import com.spire.presentation.packages.sprdt;
import com.spire.presentation.packages.sprebaa;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprgt;
import com.spire.presentation.packages.sprkhi;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprmbea;
import com.spire.presentation.packages.sprnfg;
import com.spire.presentation.packages.sprobi;
import com.spire.presentation.packages.spropm;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprqo;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprrul;
import com.spire.presentation.packages.spruig;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprvng;
import com.spire.presentation.packages.sprvrm;
import com.spire.presentation.packages.sprwci;
import com.spire.presentation.packages.sprwr;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxil;
import com.spire.presentation.packages.sprybl;
import com.spire.presentation.packages.spryhg;
import com.spire.presentation.packages.sprymg;
import com.spire.presentation.packages.sprymm;
import java.security.Key;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.security.ProviderException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class sprwmg extends sprymg {
   private Map spr_u2018_;
   private SecureRandom spr_u2020_;
   private sprvng spr_u2026_ = new sprvng(new sprrul());
   private PublicKey spr_u203C_;
   private static final Set spr_u201D_ = new HashSet();
   private static final Map spr_u2031_ = new HashMap();

   public sprwmg(sprddm sprddm, PublicKey publickey) {
      super(sprddm);
      this.spr_u2018_ = new HashMap();
      this.spr_u203C_ = publickey;
   }

   public sprwmg(PublicKey publickey) {
      super(sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded()).spr_u250F_/* $VF was: spr┏ */());
      this.spr_u2018_ = new HashMap();
      this.spr_u203C_ = publickey;
   }

   public sprwmg(AlgorithmParameterSpec algorithmparameterspec, PublicKey publickey) {
      super(spr_u252D__u2327_/* $VF was: spr┭⌧ */(publickey, algorithmparameterspec));
      this.spr_u2018_ = new HashMap();
      this.spr_u203C_ = publickey;
   }

   public sprwmg(X509Certificate x509certificate) {
      this(x509certificate.getPublicKey());
   }

   static {
      spr_u201D_.add(sprqo.spr_u2042_);
      spr_u201D_.add(sprqo.spr_u00AE_);
      spr_u201D_.add(sprdt.spr_u2046_);
      spr_u201D_.add(sprdt.spr_u00AE_);
      spr_u201D_.add(sprdt.spr_uFE3B_);
      spr_u201D_.add(sprdt.spr_u2018_);
      spr_u2031_.put("SHA1", new sprddm(sprgt.spr_u2020_, sprpen.spr_u2031_));
      spr_u2031_.put("SHA-1", new sprddm(sprgt.spr_u2020_, sprpen.spr_u2031_));
      spr_u2031_.put(sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("pcb\u0019\u0011\u001f"), new sprddm(sprwr.spr_u2243_, sprpen.spr_u2031_));
      spr_u2031_.put("SHA-224", new sprddm(sprwr.spr_u2243_, sprpen.spr_u2031_));
      spr_u2031_.put("SHA256", new sprddm(sprwr.spr_u233B_, sprpen.spr_u2031_));
      spr_u2031_.put("SHA-256", new sprddm(sprwr.spr_u233B_, sprpen.spr_u2031_));
      spr_u2031_.put("SHA384", new sprddm(sprwr.spr_u00B6_, sprpen.spr_u2031_));
      spr_u2031_.put("SHA-384", new sprddm(sprwr.spr_u00B6_, sprpen.spr_u2031_));
      spr_u2031_.put("SHA512", new sprddm(sprwr.spr_u2013_, sprpen.spr_u2031_));
      spr_u2031_.put("SHA-512", new sprddm(sprwr.spr_u2013_, sprpen.spr_u2031_));
      spr_u2031_.put(sprebaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d`\u000f\u001d\u007f\u001aa\u001a|\u001c"), new sprddm(sprwr.spr_uFE3B_, sprpen.spr_u2031_));
      spr_u2031_.put(sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("xkj\u000e\u001e\u0012\u0019\f\u0019\u0011\u001f"), new sprddm(sprwr.spr_uFE3B_, sprpen.spr_u2031_));
      spr_u2031_.put(sprebaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d`\u000f\u0005{\u0019|\u0000|\u001az\u0001"), new sprddm(sprwr.spr_uFE3B_, sprpen.spr_u2031_));
      spr_u2031_.put(sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("pcb\u001e\u0012\u0019\f\u0019\u0016\u001d"), new sprddm(sprwr.spr_u222B_, sprpen.spr_u2031_));
      spr_u2031_.put("SHA-512/256", new sprddm(sprwr.spr_u222B_, sprpen.spr_u2031_));
      spr_u2031_.put(sprebaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d`\u000f\u0005{\u0019|\u0000|\u001dx\u0001"), new sprddm(sprwr.spr_u222B_, sprpen.spr_u2031_));
   }

   public sprwmg spr_u06E9__u2326_/* $VF was: spr۩⌦ */(sprlem sprlem, String s) {
      this.spr_u2018_.put(sprlem, s);
      return this;
   }

   public sprwmg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2026_ = new sprvng(new sprkhi(provider));
      return this;
   }

   @Override
   public byte[] spr_u258E__u2013_/* $VF was: spr▎– */(sprnfg sprnfg) throws spryhg {
      byte[] abyte = null;
      if (spr_u3181__u2327_/* $VF was: sprㆁ⌧ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */())) {
         try {
            this.spr_u2020_ = sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(this.spr_u2020_);
            KeyPairGenerator keypairgenerator;
            (keypairgenerator = this.spr_u2026_.spr_u2579__u2327_/* $VF was: spr╹⌧ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */()))
               .initialize(((ECPublicKey)this.spr_u203C_).getParams(), this.spr_u2020_);
            KeyPair keypair = keypairgenerator.generateKeyPair();
            byte[] abyte4 = new byte[8];
            boolean flag = true;
            byte[] abyte1 = abyte4;
            this.spr_u2020_.nextBytes(abyte1);
            sprvhm sprvhm;
            sprvrm sprvrm;
            sprwmg sprwmg;
            if ((sprvhm = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(keypair.getPublic().getEncoded()))
               .spr_u250F_/* $VF was: spr┏ */()
               .spr_u250F_/* $VF was: spr┏ */()
               .spr_u251D__u2500_/* $VF was: spr┝─ */(sprdt.spr_u00B6_)) {
               sprvrm = new sprvrm(sprdt.spr_u2020_, sprvhm, abyte1);
               sprwmg = this;
            } else {
               sprvrm = new sprvrm(sprqo.spr_uFEFF__u2014_, sprvhm, abyte1);
               sprwmg = this;
            }

            KeyAgreement keyagreement = sprwmg.spr_u2026_.spr_u2554__u2327_/* $VF was: spr╔⌧ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */());
            keyagreement.init(keypair.getPrivate(), new sprobi(sprvrm.spr_u2525__u2500_/* $VF was: spr┥─ */()));
            keyagreement.doPhase(this.spr_u203C_, true);
            SecretKey secretkey = keyagreement.generateSecret(sprqo.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            byte[] abyte2 = spruig.spr_u3027__u2328_/* $VF was: spr〧⌨ */(sprnfg).getEncoded();
            Cipher cipher3 = this.spr_u2026_.spr_u253C__u2327_/* $VF was: spr┼⌧ */(sprqo.spr_u201D_);
            cipher3.init(3, secretkey, new sprwci(sprvrm.spr_u2153__u21C6_/* $VF was: spr⅓⇆ */(), sprvrm.spr_u2525__u2500_/* $VF was: spr┥─ */()));
            byte[] abyte3 = cipher3.wrap(new SecretKeySpec(abyte2, sprebaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tg\u001d|")));
            return new sprdrm(new sprymm(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte3, 0, 32), sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte3, 32, 36)), sprvrm)
               .spr_u2018_/* $VF was: spr‘ */();
         } catch (Exception exception) {
            throw new spryhg(
               new StringBuilder()
                  .insert(0, sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("FS@NS_JDM\u000bTYB[SBML\u0003@FR\u0019\u000b"))
                  .append(exception.getMessage())
                  .toString(),
               exception
            );
         }
      } else {
         Cipher cipher = this.spr_u2026_.spr_u2122__u2327_/* $VF was: spr™⌧ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */(), this.spr_u2018_);
         AlgorithmParameters algorithmparameters = null;

         byte[] abyte5;
         label60: {
            try {
               if (!this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprgt.spr_u2019_)) {
                  algorithmparameters = this.spr_u2026_.spr_u322E__u20DE__u2328_/* $VF was: spr㈮⃞⌨ */(this.spr_u250C_/* $VF was: spr┌ */());
               }

               Cipher cipher1;
               if (algorithmparameters != null) {
                  cipher.init(3, this.spr_u203C_, algorithmparameters, this.spr_u2020_);
                  cipher1 = cipher;
               } else {
                  cipher.init(3, this.spr_u203C_, this.spr_u2020_);
                  cipher1 = cipher;
               }

               abyte = cipher1.wrap(spruig.spr_u3027__u2328_/* $VF was: spr〧⌨ */(sprnfg));
            } catch (InvalidKeyException invalidkeyexception1) {
               abyte5 = abyte;
               break label60;
            } catch (GeneralSecurityException generalsecurityexception1) {
               abyte5 = abyte;
               break label60;
            } catch (IllegalStateException illegalstateexception) {
               abyte5 = abyte;
               break label60;
            } catch (UnsupportedOperationException unsupportedoperationexception) {
               abyte5 = abyte;
               break label60;
            } catch (ProviderException providerexception) {
               abyte5 = abyte;
               break label60;
            }

            abyte5 = abyte;
         }

         if (abyte5 == null) {
            try {
               Cipher cipher2;
               if (algorithmparameters != null) {
                  cipher.init(1, this.spr_u203C_, algorithmparameters, this.spr_u2020_);
                  cipher2 = cipher;
               } else {
                  cipher.init(1, this.spr_u203C_, this.spr_u2020_);
                  cipher2 = cipher;
               }

               return cipher2.doFinal(spruig.spr_u3027__u2328_/* $VF was: spr〧⌨ */(sprnfg).getEncoded());
            } catch (InvalidKeyException invalidkeyexception) {
               throw new spryhg(sprebaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(";F/J\"Mn\\!\b+F-Z7X:\b-G \\+F:[nC+Q"), invalidkeyexception);
            } catch (GeneralSecurityException generalsecurityexception) {
               throw new spryhg(sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("VEBION\u0003_L\u000bFE@YZ[W\u000b@DM_FEWX\u0003@FR"), generalsecurityexception);
            }
         } else {
            return abyte;
         }
      }
   }

   public sprwmg spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u2020_ = securerandom;
      return this;
   }

   public static boolean spr_u3181__u2327_/* $VF was: sprㆁ⌧ */(sprlem sprlem) {
      return spr_u201D_.contains(sprlem);
   }

   public sprwmg(AlgorithmParameters algorithmparameters, PublicKey publickey) throws InvalidParameterSpecException {
      super(spr_u252D__u2327_/* $VF was: spr┭⌧ */(publickey, algorithmparameters.getParameterSpec(AlgorithmParameterSpec.class)));
      this.spr_u2018_ = new HashMap();
      this.spr_u203C_ = publickey;
   }

   public sprwmg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2026_ = new sprvng(new sprxil(s));
      return this;
   }

   private static /* synthetic */ sprddm spr_u252D__u2327_(PublicKey arg0, AlgorithmParameterSpec arg1) {
        if (arg1 instanceof OAEPParameterSpec) {
            OAEPParameterSpec oAEPParameterSpec = (OAEPParameterSpec)arg1;
            if (oAEPParameterSpec.getMGFAlgorithm().equals(OAEPParameterSpec.DEFAULT.getMGFAlgorithm())) {
                if (oAEPParameterSpec.getPSource() instanceof PSource.PSpecified) {
                    return new sprddm(sprdl.spr_u2504__uFEFF__u2014_, (sprco)new spropm(sprwmg.spr_u257B__u2022_(oAEPParameterSpec.getDigestAlgorithm()), new sprddm(sprdl.spr_u21C6_, (sprco)sprwmg.spr_u257B__u2022_(((MGF1ParameterSpec)oAEPParameterSpec.getMGFParameters()).getDigestAlgorithm())), new sprddm(sprdl.spr_u2444_, (sprco)new sprfvg(((PSource.PSpecified)oAEPParameterSpec.getPSource()).getValue()))));
                }
                throw new IllegalArgumentException(new StringBuilder().insert(0, sprmbea.spr_u2156__u201C_((String)"^M@MDTE\u0003{pDVY@N\u0019\u000b")).append(oAEPParameterSpec.getPSource().getAlgorithm()).toString());
            }
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprebaa.spr_u2156__u201C_((String)"] C G9Fne\tnt\b")).append(oAEPParameterSpec.getMGFAlgorithm()).toString());
        }
        throw new IllegalArgumentException(new StringBuilder().insert(0, sprmbea.spr_u2156__u201C_((String)"VEHEL\\M\u000bP[FH\u0019\u000b")).append(arg1.getClass().getName()).toString());
    }

   private static /* synthetic */ sprddm spr_u257B__u2022_(String arg0) {
        sprddm sprddm2 = (sprddm)spr_u2031_.get(arg0);
        if (sprddm2 != null) {
            return sprddm2;
        }
        throw new IllegalArgumentException(new StringBuilder().insert(0, sprebaa.spr_u2156__u201C_((String)"] C G9FnL'O+[:\b I#Mt\b")).append(arg0).toString());
    }
}
