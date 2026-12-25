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
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UpdateFunctionConfigurationRequest extends AbstractModel {

    /**
    * <p>环境ID</p>
    */
    @SerializedName("EnvId")
    @Expose
    private String EnvId;

    /**
    * <p>要修改的函数名称</p>
    */
    @SerializedName("FunctionName")
    @Expose
    private String FunctionName;

    /**
    * <p>函数描述。最大支持 1000 个英文字母、数字、空格、逗号和英文句号，支持中文</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>函数运行时内存大小，默认为 128 M，可选范围64M、128 M-3072 M，以 128MB 为阶梯。</p>
    */
    @SerializedName("MemorySize")
    @Expose
    private Long MemorySize;

    /**
    * <p>函数最长执行时间，单位为秒，可选值范围 1-900 秒，默认为 3 秒</p>
    */
    @SerializedName("Timeout")
    @Expose
    private Long Timeout;

    /**
    * <p>函数的环境变量</p>
    */
    @SerializedName("Environment")
    @Expose
    private FunctionEnvironment Environment;

    /**
    * <p>函数的私有网络配置</p>
    */
    @SerializedName("VpcConfig")
    @Expose
    private FunctionVpcConfig VpcConfig;

    /**
    * <p>公网访问配置</p>
    */
    @SerializedName("PublicNetConfig")
    @Expose
    private FunctionPublicNetConfig PublicNetConfig;

    /**
    * <p>单实例多并发配置。只支持Web函数。</p>
    */
    @SerializedName("InstanceConcurrencyConfig")
    @Expose
    private InstanceConcurrencyConfig InstanceConcurrencyConfig;

    /**
    * <p>函数运行环境，创建时指定，目前不支持修改。</p>
    */
    @SerializedName("Runtime")
    @Expose
    private String Runtime;

    /**
    * <p>函数绑定的角色</p>
    */
    @SerializedName("Role")
    @Expose
    private String Role;

    /**
    * <p>在线依赖安装，TRUE 表示安装，仅支持 Node.js 函数。 </p><p>默认值：FALSE</p>
    */
    @SerializedName("InstallDependency")
    @Expose
    private String InstallDependency;

    /**
    * <p>日志投递到的cls Topic ID</p>
    */
    @SerializedName("ClsTopicId")
    @Expose
    private String ClsTopicId;

    /**
    * <p>日志投递到的cls日志集ID</p>
    */
    @SerializedName("ClsLogsetId")
    @Expose
    private String ClsLogsetId;

    /**
    * <p>在更新时是否同步发布新版本</p><p>默认值：FALSE</p>
    */
    @SerializedName("Publish")
    @Expose
    private String Publish;

    /**
    * <p>是否开启L5访问能力，TRUE 为开启，FALSE为关闭</p>
    */
    @SerializedName("L5Enable")
    @Expose
    private String L5Enable;

    /**
    * <p>函数要关联的层版本列表，层的版本会按照在列表中顺序依次覆盖。</p>
    */
    @SerializedName("Layers")
    @Expose
    private FunctionLayer [] Layers;

    /**
    * <p>函数关联的死信队列信息</p>
    */
    @SerializedName("DeadLetterConfig")
    @Expose
    private DeadLetterConfig DeadLetterConfig;

    /**
    * <p>文件系统配置入参，用于云函数绑定CFS文件系统</p>
    */
    @SerializedName("CfsConfig")
    @Expose
    private CfsConfig CfsConfig;

    /**
    * <p>函数初始化执行超时时间</p>
    */
    @SerializedName("InitTimeout")
    @Expose
    private Long InitTimeout;

    /**
    * <p>HTTP函数配置ProtocolType访问协议，当前协议可配置的参数</p>
    */
    @SerializedName("ProtocolParams")
    @Expose
    private ProtocolParams ProtocolParams;

    /**
    * <p>是否开启Dns缓存能力。只支持EVENT函数。</p><p>默认值：FALSE</p>
    */
    @SerializedName("DnsCache")
    @Expose
    private String DnsCache;

    /**
    * <p>内网访问配置</p>
    */
    @SerializedName("IntranetConfig")
    @Expose
    private IntranetConfigIn IntranetConfig;

    /**
    * <p>忽略系统日志上报</p>
    */
    @SerializedName("IgnoreSysLog")
    @Expose
    private String IgnoreSysLog;

    /**
    * <p>session源配置</p>
    */
    @SerializedName("SessionSourceConfig")
    @Expose
    private SessionSourceInfo [] SessionSourceConfig;

    /**
    * <p>请求类型</p><p>枚举值：</p><ul><li>Session-Based： 基于会话</li><li>Request-Based： 基于请求</li></ul>
    */
    @SerializedName("RequestType")
    @Expose
    private String RequestType;

    /**
     * Get <p>环境ID</p> 
     * @return EnvId <p>环境ID</p>
     */
    public String getEnvId() {
        return this.EnvId;
    }

    /**
     * Set <p>环境ID</p>
     * @param EnvId <p>环境ID</p>
     */
    public void setEnvId(String EnvId) {
        this.EnvId = EnvId;
    }

    /**
     * Get <p>要修改的函数名称</p> 
     * @return FunctionName <p>要修改的函数名称</p>
     */
    public String getFunctionName() {
        return this.FunctionName;
    }

    /**
     * Set <p>要修改的函数名称</p>
     * @param FunctionName <p>要修改的函数名称</p>
     */
    public void setFunctionName(String FunctionName) {
        this.FunctionName = FunctionName;
    }

    /**
     * Get <p>函数描述。最大支持 1000 个英文字母、数字、空格、逗号和英文句号，支持中文</p> 
     * @return Description <p>函数描述。最大支持 1000 个英文字母、数字、空格、逗号和英文句号，支持中文</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>函数描述。最大支持 1000 个英文字母、数字、空格、逗号和英文句号，支持中文</p>
     * @param Description <p>函数描述。最大支持 1000 个英文字母、数字、空格、逗号和英文句号，支持中文</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>函数运行时内存大小，默认为 128 M，可选范围64M、128 M-3072 M，以 128MB 为阶梯。</p> 
     * @return MemorySize <p>函数运行时内存大小，默认为 128 M，可选范围64M、128 M-3072 M，以 128MB 为阶梯。</p>
     */
    public Long getMemorySize() {
        return this.MemorySize;
    }

    /**
     * Set <p>函数运行时内存大小，默认为 128 M，可选范围64M、128 M-3072 M，以 128MB 为阶梯。</p>
     * @param MemorySize <p>函数运行时内存大小，默认为 128 M，可选范围64M、128 M-3072 M，以 128MB 为阶梯。</p>
     */
    public void setMemorySize(Long MemorySize) {
        this.MemorySize = MemorySize;
    }

    /**
     * Get <p>函数最长执行时间，单位为秒，可选值范围 1-900 秒，默认为 3 秒</p> 
     * @return Timeout <p>函数最长执行时间，单位为秒，可选值范围 1-900 秒，默认为 3 秒</p>
     */
    public Long getTimeout() {
        return this.Timeout;
    }

    /**
     * Set <p>函数最长执行时间，单位为秒，可选值范围 1-900 秒，默认为 3 秒</p>
     * @param Timeout <p>函数最长执行时间，单位为秒，可选值范围 1-900 秒，默认为 3 秒</p>
     */
    public void setTimeout(Long Timeout) {
        this.Timeout = Timeout;
    }

    /**
     * Get <p>函数的环境变量</p> 
     * @return Environment <p>函数的环境变量</p>
     */
    public FunctionEnvironment getEnvironment() {
        return this.Environment;
    }

    /**
     * Set <p>函数的环境变量</p>
     * @param Environment <p>函数的环境变量</p>
     */
    public void setEnvironment(FunctionEnvironment Environment) {
        this.Environment = Environment;
    }

    /**
     * Get <p>函数的私有网络配置</p> 
     * @return VpcConfig <p>函数的私有网络配置</p>
     */
    public FunctionVpcConfig getVpcConfig() {
        return this.VpcConfig;
    }

    /**
     * Set <p>函数的私有网络配置</p>
     * @param VpcConfig <p>函数的私有网络配置</p>
     */
    public void setVpcConfig(FunctionVpcConfig VpcConfig) {
        this.VpcConfig = VpcConfig;
    }

    /**
     * Get <p>公网访问配置</p> 
     * @return PublicNetConfig <p>公网访问配置</p>
     */
    public FunctionPublicNetConfig getPublicNetConfig() {
        return this.PublicNetConfig;
    }

    /**
     * Set <p>公网访问配置</p>
     * @param PublicNetConfig <p>公网访问配置</p>
     */
    public void setPublicNetConfig(FunctionPublicNetConfig PublicNetConfig) {
        this.PublicNetConfig = PublicNetConfig;
    }

    /**
     * Get <p>单实例多并发配置。只支持Web函数。</p> 
     * @return InstanceConcurrencyConfig <p>单实例多并发配置。只支持Web函数。</p>
     */
    public InstanceConcurrencyConfig getInstanceConcurrencyConfig() {
        return this.InstanceConcurrencyConfig;
    }

    /**
     * Set <p>单实例多并发配置。只支持Web函数。</p>
     * @param InstanceConcurrencyConfig <p>单实例多并发配置。只支持Web函数。</p>
     */
    public void setInstanceConcurrencyConfig(InstanceConcurrencyConfig InstanceConcurrencyConfig) {
        this.InstanceConcurrencyConfig = InstanceConcurrencyConfig;
    }

    /**
     * Get <p>函数运行环境，创建时指定，目前不支持修改。</p> 
     * @return Runtime <p>函数运行环境，创建时指定，目前不支持修改。</p>
     */
    public String getRuntime() {
        return this.Runtime;
    }

    /**
     * Set <p>函数运行环境，创建时指定，目前不支持修改。</p>
     * @param Runtime <p>函数运行环境，创建时指定，目前不支持修改。</p>
     */
    public void setRuntime(String Runtime) {
        this.Runtime = Runtime;
    }

    /**
     * Get <p>函数绑定的角色</p> 
     * @return Role <p>函数绑定的角色</p>
     */
    public String getRole() {
        return this.Role;
    }

    /**
     * Set <p>函数绑定的角色</p>
     * @param Role <p>函数绑定的角色</p>
     */
    public void setRole(String Role) {
        this.Role = Role;
    }

    /**
     * Get <p>在线依赖安装，TRUE 表示安装，仅支持 Node.js 函数。 </p><p>默认值：FALSE</p> 
     * @return InstallDependency <p>在线依赖安装，TRUE 表示安装，仅支持 Node.js 函数。 </p><p>默认值：FALSE</p>
     */
    public String getInstallDependency() {
        return this.InstallDependency;
    }

    /**
     * Set <p>在线依赖安装，TRUE 表示安装，仅支持 Node.js 函数。 </p><p>默认值：FALSE</p>
     * @param InstallDependency <p>在线依赖安装，TRUE 表示安装，仅支持 Node.js 函数。 </p><p>默认值：FALSE</p>
     */
    public void setInstallDependency(String InstallDependency) {
        this.InstallDependency = InstallDependency;
    }

    /**
     * Get <p>日志投递到的cls Topic ID</p> 
     * @return ClsTopicId <p>日志投递到的cls Topic ID</p>
     */
    public String getClsTopicId() {
        return this.ClsTopicId;
    }

    /**
     * Set <p>日志投递到的cls Topic ID</p>
     * @param ClsTopicId <p>日志投递到的cls Topic ID</p>
     */
    public void setClsTopicId(String ClsTopicId) {
        this.ClsTopicId = ClsTopicId;
    }

    /**
     * Get <p>日志投递到的cls日志集ID</p> 
     * @return ClsLogsetId <p>日志投递到的cls日志集ID</p>
     */
    public String getClsLogsetId() {
        return this.ClsLogsetId;
    }

    /**
     * Set <p>日志投递到的cls日志集ID</p>
     * @param ClsLogsetId <p>日志投递到的cls日志集ID</p>
     */
    public void setClsLogsetId(String ClsLogsetId) {
        this.ClsLogsetId = ClsLogsetId;
    }

    /**
     * Get <p>在更新时是否同步发布新版本</p><p>默认值：FALSE</p> 
     * @return Publish <p>在更新时是否同步发布新版本</p><p>默认值：FALSE</p>
     */
    public String getPublish() {
        return this.Publish;
    }

    /**
     * Set <p>在更新时是否同步发布新版本</p><p>默认值：FALSE</p>
     * @param Publish <p>在更新时是否同步发布新版本</p><p>默认值：FALSE</p>
     */
    public void setPublish(String Publish) {
        this.Publish = Publish;
    }

    /**
     * Get <p>是否开启L5访问能力，TRUE 为开启，FALSE为关闭</p> 
     * @return L5Enable <p>是否开启L5访问能力，TRUE 为开启，FALSE为关闭</p>
     */
    public String getL5Enable() {
        return this.L5Enable;
    }

    /**
     * Set <p>是否开启L5访问能力，TRUE 为开启，FALSE为关闭</p>
     * @param L5Enable <p>是否开启L5访问能力，TRUE 为开启，FALSE为关闭</p>
     */
    public void setL5Enable(String L5Enable) {
        this.L5Enable = L5Enable;
    }

    /**
     * Get <p>函数要关联的层版本列表，层的版本会按照在列表中顺序依次覆盖。</p> 
     * @return Layers <p>函数要关联的层版本列表，层的版本会按照在列表中顺序依次覆盖。</p>
     */
    public FunctionLayer [] getLayers() {
        return this.Layers;
    }

    /**
     * Set <p>函数要关联的层版本列表，层的版本会按照在列表中顺序依次覆盖。</p>
     * @param Layers <p>函数要关联的层版本列表，层的版本会按照在列表中顺序依次覆盖。</p>
     */
    public void setLayers(FunctionLayer [] Layers) {
        this.Layers = Layers;
    }

    /**
     * Get <p>函数关联的死信队列信息</p> 
     * @return DeadLetterConfig <p>函数关联的死信队列信息</p>
     */
    public DeadLetterConfig getDeadLetterConfig() {
        return this.DeadLetterConfig;
    }

    /**
     * Set <p>函数关联的死信队列信息</p>
     * @param DeadLetterConfig <p>函数关联的死信队列信息</p>
     */
    public void setDeadLetterConfig(DeadLetterConfig DeadLetterConfig) {
        this.DeadLetterConfig = DeadLetterConfig;
    }

    /**
     * Get <p>文件系统配置入参，用于云函数绑定CFS文件系统</p> 
     * @return CfsConfig <p>文件系统配置入参，用于云函数绑定CFS文件系统</p>
     */
    public CfsConfig getCfsConfig() {
        return this.CfsConfig;
    }

    /**
     * Set <p>文件系统配置入参，用于云函数绑定CFS文件系统</p>
     * @param CfsConfig <p>文件系统配置入参，用于云函数绑定CFS文件系统</p>
     */
    public void setCfsConfig(CfsConfig CfsConfig) {
        this.CfsConfig = CfsConfig;
    }

    /**
     * Get <p>函数初始化执行超时时间</p> 
     * @return InitTimeout <p>函数初始化执行超时时间</p>
     */
    public Long getInitTimeout() {
        return this.InitTimeout;
    }

    /**
     * Set <p>函数初始化执行超时时间</p>
     * @param InitTimeout <p>函数初始化执行超时时间</p>
     */
    public void setInitTimeout(Long InitTimeout) {
        this.InitTimeout = InitTimeout;
    }

    /**
     * Get <p>HTTP函数配置ProtocolType访问协议，当前协议可配置的参数</p> 
     * @return ProtocolParams <p>HTTP函数配置ProtocolType访问协议，当前协议可配置的参数</p>
     */
    public ProtocolParams getProtocolParams() {
        return this.ProtocolParams;
    }

    /**
     * Set <p>HTTP函数配置ProtocolType访问协议，当前协议可配置的参数</p>
     * @param ProtocolParams <p>HTTP函数配置ProtocolType访问协议，当前协议可配置的参数</p>
     */
    public void setProtocolParams(ProtocolParams ProtocolParams) {
        this.ProtocolParams = ProtocolParams;
    }

    /**
     * Get <p>是否开启Dns缓存能力。只支持EVENT函数。</p><p>默认值：FALSE</p> 
     * @return DnsCache <p>是否开启Dns缓存能力。只支持EVENT函数。</p><p>默认值：FALSE</p>
     */
    public String getDnsCache() {
        return this.DnsCache;
    }

    /**
     * Set <p>是否开启Dns缓存能力。只支持EVENT函数。</p><p>默认值：FALSE</p>
     * @param DnsCache <p>是否开启Dns缓存能力。只支持EVENT函数。</p><p>默认值：FALSE</p>
     */
    public void setDnsCache(String DnsCache) {
        this.DnsCache = DnsCache;
    }

    /**
     * Get <p>内网访问配置</p> 
     * @return IntranetConfig <p>内网访问配置</p>
     */
    public IntranetConfigIn getIntranetConfig() {
        return this.IntranetConfig;
    }

    /**
     * Set <p>内网访问配置</p>
     * @param IntranetConfig <p>内网访问配置</p>
     */
    public void setIntranetConfig(IntranetConfigIn IntranetConfig) {
        this.IntranetConfig = IntranetConfig;
    }

    /**
     * Get <p>忽略系统日志上报</p> 
     * @return IgnoreSysLog <p>忽略系统日志上报</p>
     */
    public String getIgnoreSysLog() {
        return this.IgnoreSysLog;
    }

    /**
     * Set <p>忽略系统日志上报</p>
     * @param IgnoreSysLog <p>忽略系统日志上报</p>
     */
    public void setIgnoreSysLog(String IgnoreSysLog) {
        this.IgnoreSysLog = IgnoreSysLog;
    }

    /**
     * Get <p>session源配置</p> 
     * @return SessionSourceConfig <p>session源配置</p>
     */
    public SessionSourceInfo [] getSessionSourceConfig() {
        return this.SessionSourceConfig;
    }

    /**
     * Set <p>session源配置</p>
     * @param SessionSourceConfig <p>session源配置</p>
     */
    public void setSessionSourceConfig(SessionSourceInfo [] SessionSourceConfig) {
        this.SessionSourceConfig = SessionSourceConfig;
    }

    /**
     * Get <p>请求类型</p><p>枚举值：</p><ul><li>Session-Based： 基于会话</li><li>Request-Based： 基于请求</li></ul> 
     * @return RequestType <p>请求类型</p><p>枚举值：</p><ul><li>Session-Based： 基于会话</li><li>Request-Based： 基于请求</li></ul>
     */
    public String getRequestType() {
        return this.RequestType;
    }

    /**
     * Set <p>请求类型</p><p>枚举值：</p><ul><li>Session-Based： 基于会话</li><li>Request-Based： 基于请求</li></ul>
     * @param RequestType <p>请求类型</p><p>枚举值：</p><ul><li>Session-Based： 基于会话</li><li>Request-Based： 基于请求</li></ul>
     */
    public void setRequestType(String RequestType) {
        this.RequestType = RequestType;
    }

    public UpdateFunctionConfigurationRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateFunctionConfigurationRequest(UpdateFunctionConfigurationRequest source) {
        if (source.EnvId != null) {
            this.EnvId = new String(source.EnvId);
        }
        if (source.FunctionName != null) {
            this.FunctionName = new String(source.FunctionName);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.MemorySize != null) {
            this.MemorySize = new Long(source.MemorySize);
        }
        if (source.Timeout != null) {
            this.Timeout = new Long(source.Timeout);
        }
        if (source.Environment != null) {
            this.Environment = new FunctionEnvironment(source.Environment);
        }
        if (source.VpcConfig != null) {
            this.VpcConfig = new FunctionVpcConfig(source.VpcConfig);
        }
        if (source.PublicNetConfig != null) {
            this.PublicNetConfig = new FunctionPublicNetConfig(source.PublicNetConfig);
        }
        if (source.InstanceConcurrencyConfig != null) {
            this.InstanceConcurrencyConfig = new InstanceConcurrencyConfig(source.InstanceConcurrencyConfig);
        }
        if (source.Runtime != null) {
            this.Runtime = new String(source.Runtime);
        }
        if (source.Role != null) {
            this.Role = new String(source.Role);
        }
        if (source.InstallDependency != null) {
            this.InstallDependency = new String(source.InstallDependency);
        }
        if (source.ClsTopicId != null) {
            this.ClsTopicId = new String(source.ClsTopicId);
        }
        if (source.ClsLogsetId != null) {
            this.ClsLogsetId = new String(source.ClsLogsetId);
        }
        if (source.Publish != null) {
            this.Publish = new String(source.Publish);
        }
        if (source.L5Enable != null) {
            this.L5Enable = new String(source.L5Enable);
        }
        if (source.Layers != null) {
            this.Layers = new FunctionLayer[source.Layers.length];
            for (int i = 0; i < source.Layers.length; i++) {
                this.Layers[i] = new FunctionLayer(source.Layers[i]);
            }
        }
        if (source.DeadLetterConfig != null) {
            this.DeadLetterConfig = new DeadLetterConfig(source.DeadLetterConfig);
        }
        if (source.CfsConfig != null) {
            this.CfsConfig = new CfsConfig(source.CfsConfig);
        }
        if (source.InitTimeout != null) {
            this.InitTimeout = new Long(source.InitTimeout);
        }
        if (source.ProtocolParams != null) {
            this.ProtocolParams = new ProtocolParams(source.ProtocolParams);
        }
        if (source.DnsCache != null) {
            this.DnsCache = new String(source.DnsCache);
        }
        if (source.IntranetConfig != null) {
            this.IntranetConfig = new IntranetConfigIn(source.IntranetConfig);
        }
        if (source.IgnoreSysLog != null) {
            this.IgnoreSysLog = new String(source.IgnoreSysLog);
        }
        if (source.SessionSourceConfig != null) {
            this.SessionSourceConfig = new SessionSourceInfo[source.SessionSourceConfig.length];
            for (int i = 0; i < source.SessionSourceConfig.length; i++) {
                this.SessionSourceConfig[i] = new SessionSourceInfo(source.SessionSourceConfig[i]);
            }
        }
        if (source.RequestType != null) {
            this.RequestType = new String(source.RequestType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EnvId", this.EnvId);
        this.setParamSimple(map, prefix + "FunctionName", this.FunctionName);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "MemorySize", this.MemorySize);
        this.setParamSimple(map, prefix + "Timeout", this.Timeout);
        this.setParamObj(map, prefix + "Environment.", this.Environment);
        this.setParamObj(map, prefix + "VpcConfig.", this.VpcConfig);
        this.setParamObj(map, prefix + "PublicNetConfig.", this.PublicNetConfig);
        this.setParamObj(map, prefix + "InstanceConcurrencyConfig.", this.InstanceConcurrencyConfig);
        this.setParamSimple(map, prefix + "Runtime", this.Runtime);
        this.setParamSimple(map, prefix + "Role", this.Role);
        this.setParamSimple(map, prefix + "InstallDependency", this.InstallDependency);
        this.setParamSimple(map, prefix + "ClsTopicId", this.ClsTopicId);
        this.setParamSimple(map, prefix + "ClsLogsetId", this.ClsLogsetId);
        this.setParamSimple(map, prefix + "Publish", this.Publish);
        this.setParamSimple(map, prefix + "L5Enable", this.L5Enable);
        this.setParamArrayObj(map, prefix + "Layers.", this.Layers);
        this.setParamObj(map, prefix + "DeadLetterConfig.", this.DeadLetterConfig);
        this.setParamObj(map, prefix + "CfsConfig.", this.CfsConfig);
        this.setParamSimple(map, prefix + "InitTimeout", this.InitTimeout);
        this.setParamObj(map, prefix + "ProtocolParams.", this.ProtocolParams);
        this.setParamSimple(map, prefix + "DnsCache", this.DnsCache);
        this.setParamObj(map, prefix + "IntranetConfig.", this.IntranetConfig);
        this.setParamSimple(map, prefix + "IgnoreSysLog", this.IgnoreSysLog);
        this.setParamArrayObj(map, prefix + "SessionSourceConfig.", this.SessionSourceConfig);
        this.setParamSimple(map, prefix + "RequestType", this.RequestType);

    }
}

