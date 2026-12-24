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
package com.tencentcloudapi.kms.v20190118.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class GenerateDataKeyRequest extends AbstractModel {

    /**
    * <p>CMK全局唯一标识符</p>
    */
    @SerializedName("KeyId")
    @Expose
    private String KeyId;

    /**
    * <p>指定生成Datakey的加密算法以及Datakey大小，AES_128或者AES_256。KeySpec 和 NumberOfBytes 必须指定一个</p>
    */
    @SerializedName("KeySpec")
    @Expose
    private String KeySpec;

    /**
    * <p>生成的DataKey的长度，同时指定NumberOfBytes和KeySpec时，以NumberOfBytes为准。最小值为1， 最大值为1024。KeySpec 和 NumberOfBytes 必须指定一个</p>
    */
    @SerializedName("NumberOfBytes")
    @Expose
    private Long NumberOfBytes;

    /**
    * <p>key/value对的json字符串，如果使用该字段，则返回的DataKey在解密时需要填入相同的字符串</p>
    */
    @SerializedName("EncryptionContext")
    @Expose
    private String EncryptionContext;

    /**
    * <p>PEM 格式公钥字符串，ML-KEM 的公钥为 RFC 4648 标准 Base64格式，支持 RSA2048，RSA3072，RSA4096，ML_KEM_768，ML_KEM_1024 和 SM2 公钥，用于对返回数据中的 Plaintext 值进行加密。若为空，则不对 Plaintext 值加密。</p>
    */
    @SerializedName("EncryptionPublicKey")
    @Expose
    private String EncryptionPublicKey;

    /**
    * <p>非对称加密算法，配合 EncryptionPublicKey 对返回数据进行加密。目前支持：SM2（以 C1C3C2 格式返回密文），SM2_C1C3C2_ASN1 （以 C1C3C2 ASN1 格式返回密文），RSAES_PKCS1_V1_5，RSAES_OAEP_SHA_1，RSAES_OAEP_SHA_256，ML_KEM_768，ML_KEM_1024。若为空，则默认为 SM2。</p>
    */
    @SerializedName("EncryptionAlgorithm")
    @Expose
    private String EncryptionAlgorithm;

    /**
    * <p>表示生成的数据密钥是否被KMS托管。1:表示被KMS托管保存,0:表示KMS不托管。</p>
    */
    @SerializedName("IsHostedByKms")
    @Expose
    private Long IsHostedByKms;

    /**
    * <p>数据密钥的名称，当IsHostedByKms为1时,必须填写。当IsHostedByKms为0时,可以不填，KMS不托管。</p>
    */
    @SerializedName("DataKeyName")
    @Expose
    private String DataKeyName;

    /**
    * <p>数据密钥 的描述，最大100字节</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>KMS 独享版对应的 HSM 集群 ID。如果指定HsmClusterId，表明根密钥在此集群里，会校验KeyId是否和HsmClusterId对应。</p>
    */
    @SerializedName("HsmClusterId")
    @Expose
    private String HsmClusterId;

    /**
    * <p>标签列表,当参数IsHostedByKms=1，数据密钥托管到kms时有效.</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>密钥派生算法，只对ML-KEM算法场景有效，可选；仅支持 HKDF-SHA256，未指定时默认使用该算法。</p>
    */
    @SerializedName("KemKdf")
    @Expose
    private String KemKdf;

    /**
    * <p>保护数据密钥的算法，只对ML-KEM算法场景有效，可选 AES_256_GCM 或 SM4_GCM；未指定时默认 AES_256_GCM。</p>
    */
    @SerializedName("DekWrapAlgorithm")
    @Expose
    private String DekWrapAlgorithm;

    /**
     * Get <p>CMK全局唯一标识符</p> 
     * @return KeyId <p>CMK全局唯一标识符</p>
     */
    public String getKeyId() {
        return this.KeyId;
    }

    /**
     * Set <p>CMK全局唯一标识符</p>
     * @param KeyId <p>CMK全局唯一标识符</p>
     */
    public void setKeyId(String KeyId) {
        this.KeyId = KeyId;
    }

    /**
     * Get <p>指定生成Datakey的加密算法以及Datakey大小，AES_128或者AES_256。KeySpec 和 NumberOfBytes 必须指定一个</p> 
     * @return KeySpec <p>指定生成Datakey的加密算法以及Datakey大小，AES_128或者AES_256。KeySpec 和 NumberOfBytes 必须指定一个</p>
     */
    public String getKeySpec() {
        return this.KeySpec;
    }

    /**
     * Set <p>指定生成Datakey的加密算法以及Datakey大小，AES_128或者AES_256。KeySpec 和 NumberOfBytes 必须指定一个</p>
     * @param KeySpec <p>指定生成Datakey的加密算法以及Datakey大小，AES_128或者AES_256。KeySpec 和 NumberOfBytes 必须指定一个</p>
     */
    public void setKeySpec(String KeySpec) {
        this.KeySpec = KeySpec;
    }

    /**
     * Get <p>生成的DataKey的长度，同时指定NumberOfBytes和KeySpec时，以NumberOfBytes为准。最小值为1， 最大值为1024。KeySpec 和 NumberOfBytes 必须指定一个</p> 
     * @return NumberOfBytes <p>生成的DataKey的长度，同时指定NumberOfBytes和KeySpec时，以NumberOfBytes为准。最小值为1， 最大值为1024。KeySpec 和 NumberOfBytes 必须指定一个</p>
     */
    public Long getNumberOfBytes() {
        return this.NumberOfBytes;
    }

    /**
     * Set <p>生成的DataKey的长度，同时指定NumberOfBytes和KeySpec时，以NumberOfBytes为准。最小值为1， 最大值为1024。KeySpec 和 NumberOfBytes 必须指定一个</p>
     * @param NumberOfBytes <p>生成的DataKey的长度，同时指定NumberOfBytes和KeySpec时，以NumberOfBytes为准。最小值为1， 最大值为1024。KeySpec 和 NumberOfBytes 必须指定一个</p>
     */
    public void setNumberOfBytes(Long NumberOfBytes) {
        this.NumberOfBytes = NumberOfBytes;
    }

    /**
     * Get <p>key/value对的json字符串，如果使用该字段，则返回的DataKey在解密时需要填入相同的字符串</p> 
     * @return EncryptionContext <p>key/value对的json字符串，如果使用该字段，则返回的DataKey在解密时需要填入相同的字符串</p>
     */
    public String getEncryptionContext() {
        return this.EncryptionContext;
    }

    /**
     * Set <p>key/value对的json字符串，如果使用该字段，则返回的DataKey在解密时需要填入相同的字符串</p>
     * @param EncryptionContext <p>key/value对的json字符串，如果使用该字段，则返回的DataKey在解密时需要填入相同的字符串</p>
     */
    public void setEncryptionContext(String EncryptionContext) {
        this.EncryptionContext = EncryptionContext;
    }

    /**
     * Get <p>PEM 格式公钥字符串，ML-KEM 的公钥为 RFC 4648 标准 Base64格式，支持 RSA2048，RSA3072，RSA4096，ML_KEM_768，ML_KEM_1024 和 SM2 公钥，用于对返回数据中的 Plaintext 值进行加密。若为空，则不对 Plaintext 值加密。</p> 
     * @return EncryptionPublicKey <p>PEM 格式公钥字符串，ML-KEM 的公钥为 RFC 4648 标准 Base64格式，支持 RSA2048，RSA3072，RSA4096，ML_KEM_768，ML_KEM_1024 和 SM2 公钥，用于对返回数据中的 Plaintext 值进行加密。若为空，则不对 Plaintext 值加密。</p>
     */
    public String getEncryptionPublicKey() {
        return this.EncryptionPublicKey;
    }

    /**
     * Set <p>PEM 格式公钥字符串，ML-KEM 的公钥为 RFC 4648 标准 Base64格式，支持 RSA2048，RSA3072，RSA4096，ML_KEM_768，ML_KEM_1024 和 SM2 公钥，用于对返回数据中的 Plaintext 值进行加密。若为空，则不对 Plaintext 值加密。</p>
     * @param EncryptionPublicKey <p>PEM 格式公钥字符串，ML-KEM 的公钥为 RFC 4648 标准 Base64格式，支持 RSA2048，RSA3072，RSA4096，ML_KEM_768，ML_KEM_1024 和 SM2 公钥，用于对返回数据中的 Plaintext 值进行加密。若为空，则不对 Plaintext 值加密。</p>
     */
    public void setEncryptionPublicKey(String EncryptionPublicKey) {
        this.EncryptionPublicKey = EncryptionPublicKey;
    }

    /**
     * Get <p>非对称加密算法，配合 EncryptionPublicKey 对返回数据进行加密。目前支持：SM2（以 C1C3C2 格式返回密文），SM2_C1C3C2_ASN1 （以 C1C3C2 ASN1 格式返回密文），RSAES_PKCS1_V1_5，RSAES_OAEP_SHA_1，RSAES_OAEP_SHA_256，ML_KEM_768，ML_KEM_1024。若为空，则默认为 SM2。</p> 
     * @return EncryptionAlgorithm <p>非对称加密算法，配合 EncryptionPublicKey 对返回数据进行加密。目前支持：SM2（以 C1C3C2 格式返回密文），SM2_C1C3C2_ASN1 （以 C1C3C2 ASN1 格式返回密文），RSAES_PKCS1_V1_5，RSAES_OAEP_SHA_1，RSAES_OAEP_SHA_256，ML_KEM_768，ML_KEM_1024。若为空，则默认为 SM2。</p>
     */
    public String getEncryptionAlgorithm() {
        return this.EncryptionAlgorithm;
    }

    /**
     * Set <p>非对称加密算法，配合 EncryptionPublicKey 对返回数据进行加密。目前支持：SM2（以 C1C3C2 格式返回密文），SM2_C1C3C2_ASN1 （以 C1C3C2 ASN1 格式返回密文），RSAES_PKCS1_V1_5，RSAES_OAEP_SHA_1，RSAES_OAEP_SHA_256，ML_KEM_768，ML_KEM_1024。若为空，则默认为 SM2。</p>
     * @param EncryptionAlgorithm <p>非对称加密算法，配合 EncryptionPublicKey 对返回数据进行加密。目前支持：SM2（以 C1C3C2 格式返回密文），SM2_C1C3C2_ASN1 （以 C1C3C2 ASN1 格式返回密文），RSAES_PKCS1_V1_5，RSAES_OAEP_SHA_1，RSAES_OAEP_SHA_256，ML_KEM_768，ML_KEM_1024。若为空，则默认为 SM2。</p>
     */
    public void setEncryptionAlgorithm(String EncryptionAlgorithm) {
        this.EncryptionAlgorithm = EncryptionAlgorithm;
    }

    /**
     * Get <p>表示生成的数据密钥是否被KMS托管。1:表示被KMS托管保存,0:表示KMS不托管。</p> 
     * @return IsHostedByKms <p>表示生成的数据密钥是否被KMS托管。1:表示被KMS托管保存,0:表示KMS不托管。</p>
     */
    public Long getIsHostedByKms() {
        return this.IsHostedByKms;
    }

    /**
     * Set <p>表示生成的数据密钥是否被KMS托管。1:表示被KMS托管保存,0:表示KMS不托管。</p>
     * @param IsHostedByKms <p>表示生成的数据密钥是否被KMS托管。1:表示被KMS托管保存,0:表示KMS不托管。</p>
     */
    public void setIsHostedByKms(Long IsHostedByKms) {
        this.IsHostedByKms = IsHostedByKms;
    }

    /**
     * Get <p>数据密钥的名称，当IsHostedByKms为1时,必须填写。当IsHostedByKms为0时,可以不填，KMS不托管。</p> 
     * @return DataKeyName <p>数据密钥的名称，当IsHostedByKms为1时,必须填写。当IsHostedByKms为0时,可以不填，KMS不托管。</p>
     */
    public String getDataKeyName() {
        return this.DataKeyName;
    }

    /**
     * Set <p>数据密钥的名称，当IsHostedByKms为1时,必须填写。当IsHostedByKms为0时,可以不填，KMS不托管。</p>
     * @param DataKeyName <p>数据密钥的名称，当IsHostedByKms为1时,必须填写。当IsHostedByKms为0时,可以不填，KMS不托管。</p>
     */
    public void setDataKeyName(String DataKeyName) {
        this.DataKeyName = DataKeyName;
    }

    /**
     * Get <p>数据密钥 的描述，最大100字节</p> 
     * @return Description <p>数据密钥 的描述，最大100字节</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>数据密钥 的描述，最大100字节</p>
     * @param Description <p>数据密钥 的描述，最大100字节</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>KMS 独享版对应的 HSM 集群 ID。如果指定HsmClusterId，表明根密钥在此集群里，会校验KeyId是否和HsmClusterId对应。</p> 
     * @return HsmClusterId <p>KMS 独享版对应的 HSM 集群 ID。如果指定HsmClusterId，表明根密钥在此集群里，会校验KeyId是否和HsmClusterId对应。</p>
     */
    public String getHsmClusterId() {
        return this.HsmClusterId;
    }

    /**
     * Set <p>KMS 独享版对应的 HSM 集群 ID。如果指定HsmClusterId，表明根密钥在此集群里，会校验KeyId是否和HsmClusterId对应。</p>
     * @param HsmClusterId <p>KMS 独享版对应的 HSM 集群 ID。如果指定HsmClusterId，表明根密钥在此集群里，会校验KeyId是否和HsmClusterId对应。</p>
     */
    public void setHsmClusterId(String HsmClusterId) {
        this.HsmClusterId = HsmClusterId;
    }

    /**
     * Get <p>标签列表,当参数IsHostedByKms=1，数据密钥托管到kms时有效.</p> 
     * @return Tags <p>标签列表,当参数IsHostedByKms=1，数据密钥托管到kms时有效.</p>
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>标签列表,当参数IsHostedByKms=1，数据密钥托管到kms时有效.</p>
     * @param Tags <p>标签列表,当参数IsHostedByKms=1，数据密钥托管到kms时有效.</p>
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>密钥派生算法，只对ML-KEM算法场景有效，可选；仅支持 HKDF-SHA256，未指定时默认使用该算法。</p> 
     * @return KemKdf <p>密钥派生算法，只对ML-KEM算法场景有效，可选；仅支持 HKDF-SHA256，未指定时默认使用该算法。</p>
     */
    public String getKemKdf() {
        return this.KemKdf;
    }

    /**
     * Set <p>密钥派生算法，只对ML-KEM算法场景有效，可选；仅支持 HKDF-SHA256，未指定时默认使用该算法。</p>
     * @param KemKdf <p>密钥派生算法，只对ML-KEM算法场景有效，可选；仅支持 HKDF-SHA256，未指定时默认使用该算法。</p>
     */
    public void setKemKdf(String KemKdf) {
        this.KemKdf = KemKdf;
    }

    /**
     * Get <p>保护数据密钥的算法，只对ML-KEM算法场景有效，可选 AES_256_GCM 或 SM4_GCM；未指定时默认 AES_256_GCM。</p> 
     * @return DekWrapAlgorithm <p>保护数据密钥的算法，只对ML-KEM算法场景有效，可选 AES_256_GCM 或 SM4_GCM；未指定时默认 AES_256_GCM。</p>
     */
    public String getDekWrapAlgorithm() {
        return this.DekWrapAlgorithm;
    }

    /**
     * Set <p>保护数据密钥的算法，只对ML-KEM算法场景有效，可选 AES_256_GCM 或 SM4_GCM；未指定时默认 AES_256_GCM。</p>
     * @param DekWrapAlgorithm <p>保护数据密钥的算法，只对ML-KEM算法场景有效，可选 AES_256_GCM 或 SM4_GCM；未指定时默认 AES_256_GCM。</p>
     */
    public void setDekWrapAlgorithm(String DekWrapAlgorithm) {
        this.DekWrapAlgorithm = DekWrapAlgorithm;
    }

    public GenerateDataKeyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GenerateDataKeyRequest(GenerateDataKeyRequest source) {
        if (source.KeyId != null) {
            this.KeyId = new String(source.KeyId);
        }
        if (source.KeySpec != null) {
            this.KeySpec = new String(source.KeySpec);
        }
        if (source.NumberOfBytes != null) {
            this.NumberOfBytes = new Long(source.NumberOfBytes);
        }
        if (source.EncryptionContext != null) {
            this.EncryptionContext = new String(source.EncryptionContext);
        }
        if (source.EncryptionPublicKey != null) {
            this.EncryptionPublicKey = new String(source.EncryptionPublicKey);
        }
        if (source.EncryptionAlgorithm != null) {
            this.EncryptionAlgorithm = new String(source.EncryptionAlgorithm);
        }
        if (source.IsHostedByKms != null) {
            this.IsHostedByKms = new Long(source.IsHostedByKms);
        }
        if (source.DataKeyName != null) {
            this.DataKeyName = new String(source.DataKeyName);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.HsmClusterId != null) {
            this.HsmClusterId = new String(source.HsmClusterId);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.KemKdf != null) {
            this.KemKdf = new String(source.KemKdf);
        }
        if (source.DekWrapAlgorithm != null) {
            this.DekWrapAlgorithm = new String(source.DekWrapAlgorithm);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "KeyId", this.KeyId);
        this.setParamSimple(map, prefix + "KeySpec", this.KeySpec);
        this.setParamSimple(map, prefix + "NumberOfBytes", this.NumberOfBytes);
        this.setParamSimple(map, prefix + "EncryptionContext", this.EncryptionContext);
        this.setParamSimple(map, prefix + "EncryptionPublicKey", this.EncryptionPublicKey);
        this.setParamSimple(map, prefix + "EncryptionAlgorithm", this.EncryptionAlgorithm);
        this.setParamSimple(map, prefix + "IsHostedByKms", this.IsHostedByKms);
        this.setParamSimple(map, prefix + "DataKeyName", this.DataKeyName);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "HsmClusterId", this.HsmClusterId);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "KemKdf", this.KemKdf);
        this.setParamSimple(map, prefix + "DekWrapAlgorithm", this.DekWrapAlgorithm);

    }
}

