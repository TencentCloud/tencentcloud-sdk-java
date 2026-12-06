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
package com.tencentcloudapi.clb.v20180317.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class QoSConfig extends AbstractModel {

    /**
    * <p>是否开启QoS功能</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>实例级别的业务默认优先级</p><p>取值范围：[0, 2]</p><p>默认值：0</p><p>优先级数值越小，优先级越高。例如0即对应P0优先级。支持3档优先级配置。</p>
    */
    @SerializedName("DefaultPriority")
    @Expose
    private Long DefaultPriority;

    /**
    * <p>实例绑定生文模型的各优先级水位配置</p>
    */
    @SerializedName("ModelWatermarks")
    @Expose
    private ModelWatermarks [] ModelWatermarks;

    /**
     * Get <p>是否开启QoS功能</p> 
     * @return Enabled <p>是否开启QoS功能</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>是否开启QoS功能</p>
     * @param Enabled <p>是否开启QoS功能</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>实例级别的业务默认优先级</p><p>取值范围：[0, 2]</p><p>默认值：0</p><p>优先级数值越小，优先级越高。例如0即对应P0优先级。支持3档优先级配置。</p> 
     * @return DefaultPriority <p>实例级别的业务默认优先级</p><p>取值范围：[0, 2]</p><p>默认值：0</p><p>优先级数值越小，优先级越高。例如0即对应P0优先级。支持3档优先级配置。</p>
     */
    public Long getDefaultPriority() {
        return this.DefaultPriority;
    }

    /**
     * Set <p>实例级别的业务默认优先级</p><p>取值范围：[0, 2]</p><p>默认值：0</p><p>优先级数值越小，优先级越高。例如0即对应P0优先级。支持3档优先级配置。</p>
     * @param DefaultPriority <p>实例级别的业务默认优先级</p><p>取值范围：[0, 2]</p><p>默认值：0</p><p>优先级数值越小，优先级越高。例如0即对应P0优先级。支持3档优先级配置。</p>
     */
    public void setDefaultPriority(Long DefaultPriority) {
        this.DefaultPriority = DefaultPriority;
    }

    /**
     * Get <p>实例绑定生文模型的各优先级水位配置</p> 
     * @return ModelWatermarks <p>实例绑定生文模型的各优先级水位配置</p>
     */
    public ModelWatermarks [] getModelWatermarks() {
        return this.ModelWatermarks;
    }

    /**
     * Set <p>实例绑定生文模型的各优先级水位配置</p>
     * @param ModelWatermarks <p>实例绑定生文模型的各优先级水位配置</p>
     */
    public void setModelWatermarks(ModelWatermarks [] ModelWatermarks) {
        this.ModelWatermarks = ModelWatermarks;
    }

    public QoSConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QoSConfig(QoSConfig source) {
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.DefaultPriority != null) {
            this.DefaultPriority = new Long(source.DefaultPriority);
        }
        if (source.ModelWatermarks != null) {
            this.ModelWatermarks = new ModelWatermarks[source.ModelWatermarks.length];
            for (int i = 0; i < source.ModelWatermarks.length; i++) {
                this.ModelWatermarks[i] = new ModelWatermarks(source.ModelWatermarks[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "DefaultPriority", this.DefaultPriority);
        this.setParamArrayObj(map, prefix + "ModelWatermarks.", this.ModelWatermarks);

    }
}

