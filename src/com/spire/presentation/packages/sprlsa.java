package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertSelector;
import java.security.cert.CertStore;
import java.security.cert.PKIXParameters;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CertSelector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class sprlsa extends PKIXParameters {
   private Set spr_u2022_;
   private boolean spr_u00AE_;
   private Set spr_u00A9_;
   public static final int spr_u2019_ = 1;
   private List spr_u00B6_;
   public static final int spr_u201C_ = 0;
   private sprb spr_u2018_;
   private Set spr_u2020_;
   private boolean spr_u2026_;
   private Set spr_u203C_;
   private int spr_u201D_ = 0;
   private List spr_u2031_;

   public boolean spr_u2526__u2021_/* $VF was: spr┦‡ */() {
      return this.spr_u2026_;
   }

   public void spr_u250F__u2021_/* $VF was: spr┏‡ */(List list) {
      if (list == null) {
         this.spr_u2031_ = new ArrayList();
      } else {
         Iterator iterator = list.iterator();

         while (iterator.hasNext()) {
            if (!(iterator.next() instanceof spro)) {
               throw new ClassCastException(sprcep.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ucx/qcqbqa`|4`r/xfg{4ba|`/vj4`r/`vdj4`fh:m{zzlmlu|`cq!a{}c:\\``fj:"));
            }
         }

         this.spr_u2031_ = new ArrayList(list);
      }
   }

   public int spr_u2516__u201D_/* $VF was: spr┖” */() {
      return this.spr_u201D_;
   }

   public List spr_u250C__u2021_/* $VF was: spr┌‡ */() {
      return Collections.unmodifiableList(this.spr_u00B6_);
   }

   public Set spr_u258F__u201D_/* $VF was: spr▏” */() {
      return Collections.unmodifiableSet(this.spr_u00A9_);
   }

   public void spr_u21AE__u2021_/* $VF was: spr↮‡ */(Set set) {
      if (set == null) {
         this.spr_u203C_.clear();
      } else {
         Iterator iterator = set.iterator();

         while (iterator.hasNext()) {
            if (!(iterator.next() instanceof sprssa)) {
               throw new ClassCastException(
                  new StringBuilder()
                     .insert(0, sprrze.spr_u2156__u201C_/* $VF was: spr⅖“ */("wCZ\u000fSCSBSAB\\\u0016@P\u000fEJB\u000f[ZE[\u0016MS\u000fYI\u0016[O_S\u000f"))
                     .append(sprssa.class.getName())
                     .append(".")
                     .toString()
               );
            }
         }

         this.spr_u203C_.clear();
         this.spr_u203C_.addAll(set);
      }
   }

   /** @deprecated */
   public void spr_u232D__u2021_/* $VF was: spr⌭‡ */(spro spro) {
      this.spr_u253A__u201D_/* $VF was: spr┺” */(spro);
   }

   public static sprlsa spr_u21C7__u201D_/* $VF was: spr⇇” */(PKIXParameters pkixparameters) {
      sprlsa sprlsa;
      try {
         sprlsa = new sprlsa(pkixparameters.getTrustAnchors());
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }

      sprlsa.spr_u232D__u201D_/* $VF was: spr⌭” */(pkixparameters);
      return sprlsa;
   }

   public sprlsa(Set set) throws InvalidAlgorithmParameterException {
      super(set);
      this.spr_u00AE_ = false;
      this.spr_u2031_ = new ArrayList();
      this.spr_u00B6_ = new ArrayList();
      this.spr_u2022_ = new HashSet();
      this.spr_u2020_ = new HashSet();
      this.spr_u00A9_ = new HashSet();
      this.spr_u203C_ = new HashSet();
   }

   public void spr_u2446__u2021_/* $VF was: spr⑆‡ */(Set set) {
      if (set == null) {
         this.spr_u00A9_.clear();
      } else {
         Iterator iterator = set.iterator();

         while (iterator.hasNext()) {
            if (!(iterator.next() instanceof String)) {
               throw new ClassCastException(sprcep.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ucx/qcqbqa`|4`r/gj`/yzg{4mq/{i4{m\u007fq/G{ffzh:"));
            }
         }

         this.spr_u00A9_.clear();
         this.spr_u00A9_.addAll(set);
      }
   }

   public List spr_u25A5__u201D_/* $VF was: spr▥” */() {
      return Collections.unmodifiableList(new ArrayList(this.spr_u2031_));
   }

   public void spr_u00A7__u2021_/* $VF was: spr§‡ */(Set set) {
      if (set == null) {
         this.spr_u2020_.clear();
      } else {
         Iterator iterator = set.iterator();

         while (iterator.hasNext()) {
            if (!(iterator.next() instanceof String)) {
               throw new ClassCastException(
                  sprrze.spr_u2156__u201C_/* $VF was: spr⅖“ */("nZC\u0016JZJ[JX[E\u000fYI\u0016\\S[\u0016BC\\B\u000fTJ\u0016@P\u000fBVFJ\u0016|B]_AQ\u0001")
               );
            }
         }

         this.spr_u2020_.clear();
         this.spr_u2020_.addAll(set);
      }
   }

   public void spr_u232D__u201D_/* $VF was: spr⌭” */(PKIXParameters pkixparameters) {
      this.setDate(pkixparameters.getDate());
      this.setCertPathCheckers(pkixparameters.getCertPathCheckers());
      this.setCertStores(pkixparameters.getCertStores());
      this.setAnyPolicyInhibited(pkixparameters.isAnyPolicyInhibited());
      this.setExplicitPolicyRequired(pkixparameters.isExplicitPolicyRequired());
      this.setPolicyMappingInhibited(pkixparameters.isPolicyMappingInhibited());
      this.setRevocationEnabled(pkixparameters.isRevocationEnabled());
      this.setInitialPolicies(pkixparameters.getInitialPolicies());
      this.setPolicyQualifiersRejected(pkixparameters.getPolicyQualifiersRejected());
      this.setSigProvider(pkixparameters.getSigProvider());
      this.setTargetCertConstraints(pkixparameters.getTargetCertConstraints());

      try {
         this.setTrustAnchors(pkixparameters.getTrustAnchors());
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }

      if (pkixparameters instanceof sprlsa) {
         sprlsa sprlsax;
         sprlsa sprlsax__local174_17 = sprlsax = (sprlsa)pkixparameters;
         this.spr_u201D_ = sprlsax__local174_17.spr_u201D_;
         this.spr_u00AE_ = sprlsax__local174_17.spr_u00AE_;
         this.spr_u2026_ = sprlsax__local174_17.spr_u2026_;
         this.spr_u2018_ = sprlsax__local174_17.spr_u2018_ == null ? null : (sprb)sprlsax__local174_17.spr_u2018_.clone();
         this.spr_u2031_ = new ArrayList(sprlsax__local174_17.spr_u2031_);
         this.spr_u00B6_ = new ArrayList(sprlsax__local174_17.spr_u00B6_);
         this.spr_u2022_ = new HashSet(sprlsax__local174_17.spr_u2022_);
         this.spr_u00A9_ = new HashSet(sprlsax__local174_17.spr_u00A9_);
         this.spr_u2020_ = new HashSet(sprlsax__local174_17.spr_u2020_);
         this.spr_u203C_ = new HashSet(sprlsax__local174_17.spr_u203C_);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ (3 ^ 5) << 1;
      int k1 = 4 << 4 ^ 1 << 1;
      int l1 = 4 << 4 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public void spr_u2158__u201D_/* $VF was: spr⅘” */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public void spr_u322C__u20DD__u201D_/* $VF was: spr㈬⃝” */(Set set) {
      if (set == null) {
         this.spr_u2022_.clear();
      } else {
         Iterator iterator = set.iterator();

         while (iterator.hasNext()) {
            if (!(iterator.next() instanceof TrustAnchor)) {
               throw new ClassCastException(
                  new StringBuilder()
                     .insert(0, sprcep.spr_u2156__u201C_/* $VF was: spr⅖“ */("Nxc4jxjyjz{g/{i4|q{4ba|`/vj4`r/`vdj4"))
                     .append(TrustAnchor.class.getName())
                     .append(".")
                     .toString()
               );
            }
         }

         this.spr_u2022_.clear();
         this.spr_u2022_.addAll(set);
      }
   }

   public void spr_u253A__u201D_/* $VF was: spr┺” */(spro spro) {
      if (spro != null) {
         this.spr_u00B6_.add(spro);
      }
   }

   @Override
   public Object clone() {
      sprlsa sprlsa;
      try {
         sprlsa = new sprlsa(this.getTrustAnchors());
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }

      sprlsa.spr_u232D__u201D_/* $VF was: spr⌭” */(this);
      return sprlsa;
   }

   @Override
   public void setCertStores(List list) {
      Iterator iterator;
      if (list != null) {
         for (Iterator iterator1 = iterator = list.iterator(); iterator1.hasNext(); iterator1 = iterator) {
            this.addCertStore((CertStore)iterator.next());
         }
      }
   }

   public void spr_u2506__u2021_/* $VF was: spr┆‡ */(int i) {
      this.spr_u201D_ = i;
   }

   public void spr_u2020__u2021_/* $VF was: spr†‡ */(boolean i) {
      this.spr_u00AE_ = (boolean)i;
   }

   public boolean spr_u25A6__u201D_/* $VF was: spr▦” */() {
      return this.spr_u00AE_;
   }

   public Set spr_u2507__u201D_/* $VF was: spr┇” */() {
      return Collections.unmodifiableSet(this.spr_u2022_);
   }

   @Override
   public void setTargetCertConstraints(CertSelector certselector) {
      super.setTargetCertConstraints(certselector);
      if (certselector != null) {
         this.spr_u2018_ = sprgma.spr_u2522__u201C_/* $VF was: spr┢“ */((X509CertSelector)certselector);
      } else {
         this.spr_u2018_ = null;
      }
   }

   public Set spr_u2579__u201D_/* $VF was: spr╹” */() {
      return Collections.unmodifiableSet(this.spr_u203C_);
   }

   public void spr_u2554__u201D_/* $VF was: spr╔” */(spro spro) {
      if (spro != null) {
         this.spr_u2031_.add(spro);
      }
   }

   public Set spr_u2508__u2021_/* $VF was: spr┈‡ */() {
      return Collections.unmodifiableSet(this.spr_u2020_);
   }

   public void spr_u2586__u201D_/* $VF was: spr▆” */(sprb sprb) {
      if (sprb != null) {
         this.spr_u2018_ = (sprb)sprb.clone();
      } else {
         this.spr_u2018_ = null;
      }
   }

   public sprb spr_u2515__u201D_/* $VF was: spr┕” */() {
      return this.spr_u2018_ != null ? (sprb)this.spr_u2018_.clone() : null;
   }
}
