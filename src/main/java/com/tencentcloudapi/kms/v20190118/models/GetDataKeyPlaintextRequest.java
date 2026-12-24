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

public class GetDataKeyPlaintextRequest extends AbstractModel {

    /**
    * <p>数据密钥的唯一标志符</p>
    */
    @SerializedName("DataKeyId")
    @Expose
    private String DataKeyId;

    /**
    * <p>PEM 格式公钥字符串，如果是ML-KEM算法的公钥则为原始 ML-KEM 公钥字节的 RFC 4648 标准 Base64，支持 RSA2048，RSA3072，RSA4096 ，ML_KEM_768，ML_KEM_1024 和 SM2 公钥，用于对返回数据中的 Plaintext 值进行加密。若为空，则不对 Plaintext 值加密。</p>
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
     * Get <p>数据密钥的唯一标志符</p> 
     * @return DataKeyId <p>数据密钥的唯一标志符</p>
     */
    public String getDataKeyId() {
        return this.DataKeyId;
    }

    /**
     * Set <p>数据密钥的唯一标志符</p>
     * @param DataKeyId <p>数据密钥的唯一标志符</p>
     */
    public void setDataKeyId(String DataKeyId) {
        this.DataKeyId = DataKeyId;
    }

    /**
     * Get <p>PEM 格式公钥字符串，如果是ML-KEM算法的公钥则为原始 ML-KEM 公钥字节的 RFC 4648 标准 Base64，支持 RSA2048，RSA3072，RSA4096 ，ML_KEM_768，ML_KEM_1024 和 SM2 公钥，用于对返回数据中的 Plaintext 值进行加密。若为空，则不对 Plaintext 值加密。</p> 
     * @return EncryptionPublicKey <p>PEM 格式公钥字符串，如果是ML-KEM算法的公钥则为原始 ML-KEM 公钥字节的 RFC 4648 标准 Base64，支持 RSA2048，RSA3072，RSA4096 ，ML_KEM_768，ML_KEM_1024 和 SM2 公钥，用于对返回数据中的 Plaintext 值进行加密。若为空，则不对 Plaintext 值加密。</p>
     */
    public String getEncryptionPublicKey() {
        return this.EncryptionPublicKey;
    }

    /**
     * Set <p>PEM 格式公钥字符串，如果是ML-KEM算法的公钥则为原始 ML-KEM 公钥字节的 RFC 4648 标准 Base64，支持 RSA2048，RSA3072，RSA4096 ，ML_KEM_768，ML_KEM_1024 和 SM2 公钥，用于对返回数据中的 Plaintext 值进行加密。若为空，则不对 Plaintext 值加密。</p>
     * @param EncryptionPublicKey <p>PEM 格式公钥字符串，如果是ML-KEM算法的公钥则为原始 ML-KEM 公钥字节的 RFC 4648 标准 Base64，支持 RSA2048，RSA3072，RSA4096 ，ML_KEM_768，ML_KEM_1024 和 SM2 公钥，用于对返回数据中的 Plaintext 值进行加密。若为空，则不对 Plaintext 值加密。</p>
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

    public GetDataKeyPlaintextRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetDataKeyPlaintextRequest(GetDataKeyPlaintextRequest source) {
        if (source.DataKeyId != null) {
            this.DataKeyId = new String(source.DataKeyId);
        }
        if (source.EncryptionPublicKey != null) {
            this.EncryptionPublicKey = new String(source.EncryptionPublicKey);
        }
        if (source.EncryptionAlgorithm != null) {
            this.EncryptionAlgorithm = new String(source.EncryptionAlgorithm);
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
        this.setParamSimple(map, prefix + "DataKeyId", this.DataKeyId);
        this.setParamSimple(map, prefix + "EncryptionPublicKey", this.EncryptionPublicKey);
        this.setParamSimple(map, prefix + "EncryptionAlgorithm", this.EncryptionAlgorithm);
        this.setParamSimple(map, prefix + "KemKdf", this.KemKdf);
        this.setParamSimple(map, prefix + "DekWrapAlgorithm", this.DekWrapAlgorithm);

    }
}

