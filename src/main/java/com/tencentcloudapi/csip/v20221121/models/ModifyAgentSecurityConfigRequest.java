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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyAgentSecurityConfigRequest extends AbstractModel {

    /**
    * <p>集团账号的成员id</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>增强日志模式：0 关闭，1 开启；省略不修改</p>
    */
    @SerializedName("EnhanceLogMode")
    @Expose
    private Long EnhanceLogMode;

    /**
    * <p>自适应威胁检测：0 关闭，1 开启；省略不修改</p>
    */
    @SerializedName("MalwarePocMode")
    @Expose
    private Long MalwarePocMode;

    /**
    * <p>日志采集类型：tcp_src_port、tcp_ingress、http_egress、http_ingress、app_access。省略不修改；全不选传 [&quot;none&quot;] 或显式空数组；none 不能混传。</p>
    */
    @SerializedName("LogCollectSettings")
    @Expose
    private String [] LogCollectSettings;

    /**
    * <p>资产选择方式：all、tag 或 direct；省略不修改范围，更新范围时必传</p>
    */
    @SerializedName("AssetSelectionType")
    @Expose
    private String AssetSelectionType;

    /**
    * <p>tag 模式选中的标签 ID</p>
    */
    @SerializedName("TagIds")
    @Expose
    private String [] TagIds;

    /**
    * <p>direct 模式直选的主机实例 ID</p>
    */
    @SerializedName("InstanceIDs")
    @Expose
    private String [] InstanceIDs;

    /**
    * <p>all 模式排除的主机实例 ID</p>
    */
    @SerializedName("ExcludeInstanceIDs")
    @Expose
    private String [] ExcludeInstanceIDs;

    /**
     * Get <p>集团账号的成员id</p> 
     * @return MemberId <p>集团账号的成员id</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>集团账号的成员id</p>
     * @param MemberId <p>集团账号的成员id</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>增强日志模式：0 关闭，1 开启；省略不修改</p> 
     * @return EnhanceLogMode <p>增强日志模式：0 关闭，1 开启；省略不修改</p>
     */
    public Long getEnhanceLogMode() {
        return this.EnhanceLogMode;
    }

    /**
     * Set <p>增强日志模式：0 关闭，1 开启；省略不修改</p>
     * @param EnhanceLogMode <p>增强日志模式：0 关闭，1 开启；省略不修改</p>
     */
    public void setEnhanceLogMode(Long EnhanceLogMode) {
        this.EnhanceLogMode = EnhanceLogMode;
    }

    /**
     * Get <p>自适应威胁检测：0 关闭，1 开启；省略不修改</p> 
     * @return MalwarePocMode <p>自适应威胁检测：0 关闭，1 开启；省略不修改</p>
     */
    public Long getMalwarePocMode() {
        return this.MalwarePocMode;
    }

    /**
     * Set <p>自适应威胁检测：0 关闭，1 开启；省略不修改</p>
     * @param MalwarePocMode <p>自适应威胁检测：0 关闭，1 开启；省略不修改</p>
     */
    public void setMalwarePocMode(Long MalwarePocMode) {
        this.MalwarePocMode = MalwarePocMode;
    }

    /**
     * Get <p>日志采集类型：tcp_src_port、tcp_ingress、http_egress、http_ingress、app_access。省略不修改；全不选传 [&quot;none&quot;] 或显式空数组；none 不能混传。</p> 
     * @return LogCollectSettings <p>日志采集类型：tcp_src_port、tcp_ingress、http_egress、http_ingress、app_access。省略不修改；全不选传 [&quot;none&quot;] 或显式空数组；none 不能混传。</p>
     */
    public String [] getLogCollectSettings() {
        return this.LogCollectSettings;
    }

    /**
     * Set <p>日志采集类型：tcp_src_port、tcp_ingress、http_egress、http_ingress、app_access。省略不修改；全不选传 [&quot;none&quot;] 或显式空数组；none 不能混传。</p>
     * @param LogCollectSettings <p>日志采集类型：tcp_src_port、tcp_ingress、http_egress、http_ingress、app_access。省略不修改；全不选传 [&quot;none&quot;] 或显式空数组；none 不能混传。</p>
     */
    public void setLogCollectSettings(String [] LogCollectSettings) {
        this.LogCollectSettings = LogCollectSettings;
    }

    /**
     * Get <p>资产选择方式：all、tag 或 direct；省略不修改范围，更新范围时必传</p> 
     * @return AssetSelectionType <p>资产选择方式：all、tag 或 direct；省略不修改范围，更新范围时必传</p>
     */
    public String getAssetSelectionType() {
        return this.AssetSelectionType;
    }

    /**
     * Set <p>资产选择方式：all、tag 或 direct；省略不修改范围，更新范围时必传</p>
     * @param AssetSelectionType <p>资产选择方式：all、tag 或 direct；省略不修改范围，更新范围时必传</p>
     */
    public void setAssetSelectionType(String AssetSelectionType) {
        this.AssetSelectionType = AssetSelectionType;
    }

    /**
     * Get <p>tag 模式选中的标签 ID</p> 
     * @return TagIds <p>tag 模式选中的标签 ID</p>
     */
    public String [] getTagIds() {
        return this.TagIds;
    }

    /**
     * Set <p>tag 模式选中的标签 ID</p>
     * @param TagIds <p>tag 模式选中的标签 ID</p>
     */
    public void setTagIds(String [] TagIds) {
        this.TagIds = TagIds;
    }

    /**
     * Get <p>direct 模式直选的主机实例 ID</p> 
     * @return InstanceIDs <p>direct 模式直选的主机实例 ID</p>
     */
    public String [] getInstanceIDs() {
        return this.InstanceIDs;
    }

    /**
     * Set <p>direct 模式直选的主机实例 ID</p>
     * @param InstanceIDs <p>direct 模式直选的主机实例 ID</p>
     */
    public void setInstanceIDs(String [] InstanceIDs) {
        this.InstanceIDs = InstanceIDs;
    }

    /**
     * Get <p>all 模式排除的主机实例 ID</p> 
     * @return ExcludeInstanceIDs <p>all 模式排除的主机实例 ID</p>
     */
    public String [] getExcludeInstanceIDs() {
        return this.ExcludeInstanceIDs;
    }

    /**
     * Set <p>all 模式排除的主机实例 ID</p>
     * @param ExcludeInstanceIDs <p>all 模式排除的主机实例 ID</p>
     */
    public void setExcludeInstanceIDs(String [] ExcludeInstanceIDs) {
        this.ExcludeInstanceIDs = ExcludeInstanceIDs;
    }

    public ModifyAgentSecurityConfigRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAgentSecurityConfigRequest(ModifyAgentSecurityConfigRequest source) {
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.EnhanceLogMode != null) {
            this.EnhanceLogMode = new Long(source.EnhanceLogMode);
        }
        if (source.MalwarePocMode != null) {
            this.MalwarePocMode = new Long(source.MalwarePocMode);
        }
        if (source.LogCollectSettings != null) {
            this.LogCollectSettings = new String[source.LogCollectSettings.length];
            for (int i = 0; i < source.LogCollectSettings.length; i++) {
                this.LogCollectSettings[i] = new String(source.LogCollectSettings[i]);
            }
        }
        if (source.AssetSelectionType != null) {
            this.AssetSelectionType = new String(source.AssetSelectionType);
        }
        if (source.TagIds != null) {
            this.TagIds = new String[source.TagIds.length];
            for (int i = 0; i < source.TagIds.length; i++) {
                this.TagIds[i] = new String(source.TagIds[i]);
            }
        }
        if (source.InstanceIDs != null) {
            this.InstanceIDs = new String[source.InstanceIDs.length];
            for (int i = 0; i < source.InstanceIDs.length; i++) {
                this.InstanceIDs[i] = new String(source.InstanceIDs[i]);
            }
        }
        if (source.ExcludeInstanceIDs != null) {
            this.ExcludeInstanceIDs = new String[source.ExcludeInstanceIDs.length];
            for (int i = 0; i < source.ExcludeInstanceIDs.length; i++) {
                this.ExcludeInstanceIDs[i] = new String(source.ExcludeInstanceIDs[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamSimple(map, prefix + "EnhanceLogMode", this.EnhanceLogMode);
        this.setParamSimple(map, prefix + "MalwarePocMode", this.MalwarePocMode);
        this.setParamArraySimple(map, prefix + "LogCollectSettings.", this.LogCollectSettings);
        this.setParamSimple(map, prefix + "AssetSelectionType", this.AssetSelectionType);
        this.setParamArraySimple(map, prefix + "TagIds.", this.TagIds);
        this.setParamArraySimple(map, prefix + "InstanceIDs.", this.InstanceIDs);
        this.setParamArraySimple(map, prefix + "ExcludeInstanceIDs.", this.ExcludeInstanceIDs);

    }
}

