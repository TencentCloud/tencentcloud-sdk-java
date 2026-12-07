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
package com.tencentcloudapi.ssm.v20190923.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class GetSSHKeyPairValueRequest extends AbstractModel {

    /**
    * <p>凭据名称，此凭据只能为SSH密钥对凭据类型。</p><p>读取本人凭据时，SecretName 与 SSHKeyId 至少填写一项；读取其他账号分享的凭据时，必须填写 SecretName。两者同时填写时须对应同一凭据。</p>
    */
    @SerializedName("SecretName")
    @Expose
    private String SecretName;

    /**
    * <p>密钥对ID，是云服务器中密钥对的唯一标识。</p>
    */
    @SerializedName("SSHKeyId")
    @Expose
    private String SSHKeyId;

    /**
    * <p>凭据所属账号的 AppId。</p><p>默认值：0</p><p>读取其他账号分享的凭据时，填写分享方的 AppId，并同时传入 SecretName；需满足分享授权及相关账号关系要求。不传、传 0 或传入当前账号 AppId 时，读取当前账号的凭据。</p>
    */
    @SerializedName("SecretOwnerAppId")
    @Expose
    private Long SecretOwnerAppId;

    /**
     * Get <p>凭据名称，此凭据只能为SSH密钥对凭据类型。</p><p>读取本人凭据时，SecretName 与 SSHKeyId 至少填写一项；读取其他账号分享的凭据时，必须填写 SecretName。两者同时填写时须对应同一凭据。</p> 
     * @return SecretName <p>凭据名称，此凭据只能为SSH密钥对凭据类型。</p><p>读取本人凭据时，SecretName 与 SSHKeyId 至少填写一项；读取其他账号分享的凭据时，必须填写 SecretName。两者同时填写时须对应同一凭据。</p>
     */
    public String getSecretName() {
        return this.SecretName;
    }

    /**
     * Set <p>凭据名称，此凭据只能为SSH密钥对凭据类型。</p><p>读取本人凭据时，SecretName 与 SSHKeyId 至少填写一项；读取其他账号分享的凭据时，必须填写 SecretName。两者同时填写时须对应同一凭据。</p>
     * @param SecretName <p>凭据名称，此凭据只能为SSH密钥对凭据类型。</p><p>读取本人凭据时，SecretName 与 SSHKeyId 至少填写一项；读取其他账号分享的凭据时，必须填写 SecretName。两者同时填写时须对应同一凭据。</p>
     */
    public void setSecretName(String SecretName) {
        this.SecretName = SecretName;
    }

    /**
     * Get <p>密钥对ID，是云服务器中密钥对的唯一标识。</p> 
     * @return SSHKeyId <p>密钥对ID，是云服务器中密钥对的唯一标识。</p>
     */
    public String getSSHKeyId() {
        return this.SSHKeyId;
    }

    /**
     * Set <p>密钥对ID，是云服务器中密钥对的唯一标识。</p>
     * @param SSHKeyId <p>密钥对ID，是云服务器中密钥对的唯一标识。</p>
     */
    public void setSSHKeyId(String SSHKeyId) {
        this.SSHKeyId = SSHKeyId;
    }

    /**
     * Get <p>凭据所属账号的 AppId。</p><p>默认值：0</p><p>读取其他账号分享的凭据时，填写分享方的 AppId，并同时传入 SecretName；需满足分享授权及相关账号关系要求。不传、传 0 或传入当前账号 AppId 时，读取当前账号的凭据。</p> 
     * @return SecretOwnerAppId <p>凭据所属账号的 AppId。</p><p>默认值：0</p><p>读取其他账号分享的凭据时，填写分享方的 AppId，并同时传入 SecretName；需满足分享授权及相关账号关系要求。不传、传 0 或传入当前账号 AppId 时，读取当前账号的凭据。</p>
     */
    public Long getSecretOwnerAppId() {
        return this.SecretOwnerAppId;
    }

    /**
     * Set <p>凭据所属账号的 AppId。</p><p>默认值：0</p><p>读取其他账号分享的凭据时，填写分享方的 AppId，并同时传入 SecretName；需满足分享授权及相关账号关系要求。不传、传 0 或传入当前账号 AppId 时，读取当前账号的凭据。</p>
     * @param SecretOwnerAppId <p>凭据所属账号的 AppId。</p><p>默认值：0</p><p>读取其他账号分享的凭据时，填写分享方的 AppId，并同时传入 SecretName；需满足分享授权及相关账号关系要求。不传、传 0 或传入当前账号 AppId 时，读取当前账号的凭据。</p>
     */
    public void setSecretOwnerAppId(Long SecretOwnerAppId) {
        this.SecretOwnerAppId = SecretOwnerAppId;
    }

    public GetSSHKeyPairValueRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetSSHKeyPairValueRequest(GetSSHKeyPairValueRequest source) {
        if (source.SecretName != null) {
            this.SecretName = new String(source.SecretName);
        }
        if (source.SSHKeyId != null) {
            this.SSHKeyId = new String(source.SSHKeyId);
        }
        if (source.SecretOwnerAppId != null) {
            this.SecretOwnerAppId = new Long(source.SecretOwnerAppId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SecretName", this.SecretName);
        this.setParamSimple(map, prefix + "SSHKeyId", this.SSHKeyId);
        this.setParamSimple(map, prefix + "SecretOwnerAppId", this.SecretOwnerAppId);

    }
}

