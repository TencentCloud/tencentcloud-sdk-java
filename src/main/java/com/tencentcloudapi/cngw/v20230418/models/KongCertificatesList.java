/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class KongCertificatesList extends AbstractModel {

    /**
    * <p>证书列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CertificatesList")
    @Expose
    private KongCertificatesPreview [] CertificatesList;

    /**
    * <p>证书列表总数</p>
    */
    @SerializedName("Total")
    @Expose
    private Long Total;

    /**
    * <p>分页</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Pages")
    @Expose
    private Long Pages;

    /**
     * Get <p>证书列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CertificatesList <p>证书列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public KongCertificatesPreview [] getCertificatesList() {
        return this.CertificatesList;
    }

    /**
     * Set <p>证书列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CertificatesList <p>证书列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCertificatesList(KongCertificatesPreview [] CertificatesList) {
        this.CertificatesList = CertificatesList;
    }

    /**
     * Get <p>证书列表总数</p> 
     * @return Total <p>证书列表总数</p>
     */
    public Long getTotal() {
        return this.Total;
    }

    /**
     * Set <p>证书列表总数</p>
     * @param Total <p>证书列表总数</p>
     */
    public void setTotal(Long Total) {
        this.Total = Total;
    }

    /**
     * Get <p>分页</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Pages <p>分页</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @deprecated
     */
    @Deprecated
    public Long getPages() {
        return this.Pages;
    }

    /**
     * Set <p>分页</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Pages <p>分页</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @deprecated
     */
    @Deprecated
    public void setPages(Long Pages) {
        this.Pages = Pages;
    }

    public KongCertificatesList() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public KongCertificatesList(KongCertificatesList source) {
        if (source.CertificatesList != null) {
            this.CertificatesList = new KongCertificatesPreview[source.CertificatesList.length];
            for (int i = 0; i < source.CertificatesList.length; i++) {
                this.CertificatesList[i] = new KongCertificatesPreview(source.CertificatesList[i]);
            }
        }
        if (source.Total != null) {
            this.Total = new Long(source.Total);
        }
        if (source.Pages != null) {
            this.Pages = new Long(source.Pages);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "CertificatesList.", this.CertificatesList);
        this.setParamSimple(map, prefix + "Total", this.Total);
        this.setParamSimple(map, prefix + "Pages", this.Pages);

    }
}

