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

/** @deprecated */
public class sprpre extends PKIXParameters {
   private Set spr_u2022_;
   private boolean spr_u00AE_;
   private Set spr_u00A9_;
   private Set spr_u2019_;
   public static final int spr_u00B6_ = 1;
   private Set spr_u201C_;
   private int spr_u2018_ = 0;
   private boolean spr_u2020_ = false;
   private List spr_u2026_ = new ArrayList();
   private sprhd spr_u203C_;
   private List spr_u201D_ = new ArrayList();
   public static final int spr_u2031_ = 0;

   public void spr_u322C__u20DD__u201D_/* $VF was: spr㈬⃝” */(Set set) {
      if (set == null) {
         this.spr_u00A9_.clear();
      } else {
         Iterator iterator = set.iterator();

         while (iterator.hasNext()) {
            if (!(iterator.next() instanceof TrustAnchor)) {
               throw new ClassCastException(
                  new StringBuilder()
                     .insert(
                        0,
                        sprnica.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "c\u0011N]G\u0011G\u0010G\u0013V\u000e\u0002\u0012D]Q\u0018V]O\bQ\t\u0002\u001fG]M\u001b\u0002\t[\rG]"
                        )
                     )
                     .append(TrustAnchor.class.getName())
                     .append(".")
                     .toString()
               );
            }
         }

         this.spr_u00A9_.clear();
         this.spr_u00A9_.addAll(set);
      }
   }

   public Set spr_u2508__u2021_/* $VF was: spr┈‡ */() {
      return Collections.unmodifiableSet(this.spr_u2019_);
   }

   /** @deprecated */
   public void spr_u2527__u222C_/* $VF was: spr┧∬ */(sprug sprug) {
      this.spr_u2507__u222D_/* $VF was: spr┇∭ */(sprug);
   }

   public static sprpre spr_u21C7__u201D_/* $VF was: spr⇇” */(PKIXParameters pkixparameters) {
      sprpre sprpre;
      try {
         sprpre = new sprpre(pkixparameters.getTrustAnchors());
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }

      sprpre.spr_u232D__u201D_/* $VF was: spr⌭” */(pkixparameters);
      return sprpre;
   }

   public Set spr_u2507__u201D_/* $VF was: spr┇” */() {
      return Collections.unmodifiableSet(this.spr_u00A9_);
   }

   public Set spr_u258F__u201D_/* $VF was: spr▏” */() {
      return Collections.unmodifiableSet(this.spr_u201C_);
   }

   public List spr_u25A5__u201D_/* $VF was: spr▥” */() {
      return Collections.unmodifiableList(new ArrayList(this.spr_u2026_));
   }

   public List spr_u250C__u2021_/* $VF was: spr┌‡ */() {
      return Collections.unmodifiableList(this.spr_u201D_);
   }

   public void spr_u2158__u201D_/* $VF was: spr⅘” */(boolean i) {
      this.spr_u00AE_ = (boolean)i;
   }

   public sprhd spr_u2515__u201D_/* $VF was: spr┕” */() {
      return this.spr_u203C_ != null ? (sprhd)this.spr_u203C_.clone() : null;
   }

   public void spr_u21AE__u2021_/* $VF was: spr↮‡ */(Set set) {
      if (set == null) {
         this.spr_u2022_.clear();
      } else {
         Iterator iterator = set.iterator();

         while (iterator.hasNext()) {
            if (!(iterator.next() instanceof sprzqe)) {
               throw new ClassCastException(
                  new StringBuilder()
                     .insert(0, sprnkha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019`4,=`=a=b,\u007fxc>,+i,,5y+xxn=,7jxx!|=,"))
                     .append(sprzqe.class.getName())
                     .append(".")
                     .toString()
               );
            }
         }

         this.spr_u2022_.clear();
         this.spr_u2022_.addAll(set);
      }
   }

   @Override
   public void setTargetCertConstraints(CertSelector certselector) {
      super.setTargetCertConstraints(certselector);
      if (certselector != null) {
         this.spr_u203C_ = sprhve.spr_u2522__u201C_/* $VF was: spr┢“ */((X509CertSelector)certselector);
      } else {
         this.spr_u203C_ = null;
      }
   }

   public void spr_u2506__u2021_/* $VF was: spr┆‡ */(int i) {
      this.spr_u2018_ = i;
   }

   /** @deprecated */
   public void spr_u2507__u222D_/* $VF was: spr┇∭ */(sprug sprug) {
      if (sprug != null) {
         this.spr_u201D_.add(sprug);
      }
   }

   public void spr_u2020__u2021_/* $VF was: spr†‡ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public void spr_u00A7__u2021_/* $VF was: spr§‡ */(Set set) {
      if (set == null) {
         this.spr_u2019_.clear();
      } else {
         Iterator iterator = set.iterator();

         while (iterator.hasNext()) {
            if (!(iterator.next() instanceof String)) {
               throw new ClassCastException(
                  sprnica.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "<N\u0011\u0002\u0018N\u0018O\u0018L\tQ]M\u001b\u0002\u000eG\t\u0002\u0010W\u000eV]@\u0018\u0002\u0012D]V\u0004R\u0018\u0002.V\u000fK\u0013ES"
                  )
               );
            }
         }

         this.spr_u2019_.clear();
         this.spr_u2019_.addAll(set);
      }
   }

   @Override
   public Object clone() {
      sprpre sprpre;
      try {
         sprpre = new sprpre(this.getTrustAnchors());
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }

      sprpre.spr_u232D__u201D_/* $VF was: spr⌭” */(this);
      return sprpre;
   }

   public boolean spr_u25A6__u201D_/* $VF was: spr▦” */() {
      return this.spr_u2020_;
   }

   public void spr_u2446__u2021_/* $VF was: spr⑆‡ */(Set set) {
      if (set == null) {
         this.spr_u201C_.clear();
      } else {
         Iterator iterator = set.iterator();

         while (iterator.hasNext()) {
            if (!(iterator.next() instanceof String)) {
               throw new ClassCastException(sprnkha.spr_u2156__u201C_/* $VF was: spr⅖“ */("M4`xi4i5i6x+,7jx\u007f=xxa-\u007f,,:ixc>,,u(ix_,~1b?\""));
            }
         }

         this.spr_u201C_.clear();
         this.spr_u201C_.addAll(set);
      }
   }

   public boolean spr_u2526__u2021_/* $VF was: spr┦‡ */() {
      return this.spr_u00AE_;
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

   public Set spr_u2579__u201D_/* $VF was: spr╹” */() {
      return Collections.unmodifiableSet(this.spr_u2022_);
   }

   public void spr_u2026__u222D_/* $VF was: spr…∭ */(sprug sprug) {
      if (sprug != null) {
         this.spr_u2026_.add(sprug);
      }
   }

   public void spr_u222F__u222C_/* $VF was: spr∯∬ */(sprhd sprhd) {
      if (sprhd != null) {
         this.spr_u203C_ = (sprhd)sprhd.clone();
      } else {
         this.spr_u203C_ = null;
      }
   }

   public int spr_u2516__u201D_/* $VF was: spr┖” */() {
      return this.spr_u2018_;
   }

   public void spr_u250F__u2021_/* $VF was: spr┏‡ */(List list) {
      if (list == null) {
         this.spr_u2026_ = new ArrayList();
      } else {
         Iterator iterator = list.iterator();

         while (iterator.hasNext()) {
            if (!(iterator.next() instanceof sprug)) {
               throw new ClassCastException(
                  sprnica.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "<N\u0011\u0002\u0018N\u0018O\u0018L\tQ]M\u001b\u0002\u0011K\u000eV]O\bQ\t\u0002\u001fG]M\u001b\u0002\t[\rG]A\u0012OSQ\rK\u000fGSR\u000eO\u0012F\u0018NSQ\u0018A\bP\u0014V\u0004\f\bV\u0014NSq\tM\u000fGS"
                  )
               );
            }
         }

         this.spr_u2026_ = new ArrayList(list);
      }
   }

   public sprpre(Set set) throws InvalidAlgorithmParameterException {
      super(set);
      this.spr_u00A9_ = new HashSet();
      this.spr_u2019_ = new HashSet();
      this.spr_u201C_ = new HashSet();
      this.spr_u2022_ = new HashSet();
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

      if (pkixparameters instanceof sprpre) {
         sprpre sprprex;
         sprpre sprprex__local292_17 = sprprex = (sprpre)pkixparameters;
         this.spr_u2018_ = sprprex__local292_17.spr_u2018_;
         this.spr_u2020_ = sprprex__local292_17.spr_u2020_;
         this.spr_u00AE_ = sprprex__local292_17.spr_u00AE_;
         this.spr_u203C_ = sprprex__local292_17.spr_u203C_ == null ? null : (sprhd)sprprex__local292_17.spr_u203C_.clone();
         this.spr_u2026_ = new ArrayList(sprprex__local292_17.spr_u2026_);
         this.spr_u201D_ = new ArrayList(sprprex__local292_17.spr_u201D_);
         this.spr_u00A9_ = new HashSet(sprprex__local292_17.spr_u00A9_);
         this.spr_u201C_ = new HashSet(sprprex__local292_17.spr_u201C_);
         this.spr_u2019_ = new HashSet(sprprex__local292_17.spr_u2019_);
         this.spr_u2022_ = new HashSet(sprprex__local292_17.spr_u2022_);
      }
   }
}
