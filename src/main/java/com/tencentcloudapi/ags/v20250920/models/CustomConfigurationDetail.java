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
package com.tencentcloudapi.ags.v20250920.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CustomConfigurationDetail extends AbstractModel {

    /**
    * <p>镜像地址</p>
    */
    @SerializedName("Image")
    @Expose
    private String Image;

    /**
    * <p>镜像仓库类型：<code>enterprise</code>、<code>personal</code>、<code>custom</code>。</p><p>枚举值：</p><ul><li>enterprise： TCR 企业容器镜像服务</li><li>personal： CCR 个人容器镜像服务</li></ul>
    */
    @SerializedName("ImageRegistryType")
    @Expose
    private String ImageRegistryType;

    /**
    * <p>镜像 Digest</p>
    */
    @SerializedName("ImageDigest")
    @Expose
    private String ImageDigest;

    /**
    * <p>启动命令</p>
    */
    @SerializedName("Command")
    @Expose
    private String [] Command;

    /**
    * <p>启动参数</p>
    */
    @SerializedName("Args")
    @Expose
    private String [] Args;

    /**
    * <p>环境变量</p>
    */
    @SerializedName("Env")
    @Expose
    private EnvVar [] Env;

    /**
    * <p>端口配置</p>
    */
    @SerializedName("Ports")
    @Expose
    private PortConfiguration [] Ports;

    /**
    * <p>资源配置</p>
    */
    @SerializedName("Resources")
    @Expose
    private ResourceConfiguration Resources;

    /**
    * <p>探针配置</p>
    */
    @SerializedName("Probe")
    @Expose
    private ProbeConfiguration Probe;

    /**
    * <p>沙箱 DNS 配置</p>
    */
    @SerializedName("DNSConfig")
    @Expose
    private DNSConfig DNSConfig;

    /**
    * <p>沙箱安全上下文</p>
    */
    @SerializedName("SecurityContext")
    @Expose
    private SecurityContext SecurityContext;

    /**
    * <p>已保存的业务容器 HTTP 存活探针配置</p><p>未声明时省略此字段。重启策略为 Never 时，返回配置不代表正在执行存活探测。</p>
    */
    @SerializedName("LivenessProbe")
    @Expose
    private LivenessProbeConfiguration LivenessProbe;

    /**
    * <p>已保存的业务容器重启策略</p><p>枚举值：</p><ul><li>Always： 存活探测连续失败达到阈值时，按重启配置自动重启业务容器。</li><li>Never： 不自动重启业务容器。当前仅保存存活探针配置，不执行业务存活探测。</li></ul><p>未声明策略时可省略此字段。</p>
    */
    @SerializedName("RestartPolicy")
    @Expose
    private String RestartPolicy;

    /**
    * <p>已保存的业务容器自动重启配置</p><p>未指定的子字段不返回。MaxRestarts 为 0 表示重启次数不限。</p>
    */
    @SerializedName("RestartConfig")
    @Expose
    private RestartConfiguration RestartConfig;

    /**
     * Get <p>镜像地址</p> 
     * @return Image <p>镜像地址</p>
     */
    public String getImage() {
        return this.Image;
    }

    /**
     * Set <p>镜像地址</p>
     * @param Image <p>镜像地址</p>
     */
    public void setImage(String Image) {
        this.Image = Image;
    }

    /**
     * Get <p>镜像仓库类型：<code>enterprise</code>、<code>personal</code>、<code>custom</code>。</p><p>枚举值：</p><ul><li>enterprise： TCR 企业容器镜像服务</li><li>personal： CCR 个人容器镜像服务</li></ul> 
     * @return ImageRegistryType <p>镜像仓库类型：<code>enterprise</code>、<code>personal</code>、<code>custom</code>。</p><p>枚举值：</p><ul><li>enterprise： TCR 企业容器镜像服务</li><li>personal： CCR 个人容器镜像服务</li></ul>
     */
    public String getImageRegistryType() {
        return this.ImageRegistryType;
    }

    /**
     * Set <p>镜像仓库类型：<code>enterprise</code>、<code>personal</code>、<code>custom</code>。</p><p>枚举值：</p><ul><li>enterprise： TCR 企业容器镜像服务</li><li>personal： CCR 个人容器镜像服务</li></ul>
     * @param ImageRegistryType <p>镜像仓库类型：<code>enterprise</code>、<code>personal</code>、<code>custom</code>。</p><p>枚举值：</p><ul><li>enterprise： TCR 企业容器镜像服务</li><li>personal： CCR 个人容器镜像服务</li></ul>
     */
    public void setImageRegistryType(String ImageRegistryType) {
        this.ImageRegistryType = ImageRegistryType;
    }

    /**
     * Get <p>镜像 Digest</p> 
     * @return ImageDigest <p>镜像 Digest</p>
     */
    public String getImageDigest() {
        return this.ImageDigest;
    }

    /**
     * Set <p>镜像 Digest</p>
     * @param ImageDigest <p>镜像 Digest</p>
     */
    public void setImageDigest(String ImageDigest) {
        this.ImageDigest = ImageDigest;
    }

    /**
     * Get <p>启动命令</p> 
     * @return Command <p>启动命令</p>
     */
    public String [] getCommand() {
        return this.Command;
    }

    /**
     * Set <p>启动命令</p>
     * @param Command <p>启动命令</p>
     */
    public void setCommand(String [] Command) {
        this.Command = Command;
    }

    /**
     * Get <p>启动参数</p> 
     * @return Args <p>启动参数</p>
     */
    public String [] getArgs() {
        return this.Args;
    }

    /**
     * Set <p>启动参数</p>
     * @param Args <p>启动参数</p>
     */
    public void setArgs(String [] Args) {
        this.Args = Args;
    }

    /**
     * Get <p>环境变量</p> 
     * @return Env <p>环境变量</p>
     */
    public EnvVar [] getEnv() {
        return this.Env;
    }

    /**
     * Set <p>环境变量</p>
     * @param Env <p>环境变量</p>
     */
    public void setEnv(EnvVar [] Env) {
        this.Env = Env;
    }

    /**
     * Get <p>端口配置</p> 
     * @return Ports <p>端口配置</p>
     */
    public PortConfiguration [] getPorts() {
        return this.Ports;
    }

    /**
     * Set <p>端口配置</p>
     * @param Ports <p>端口配置</p>
     */
    public void setPorts(PortConfiguration [] Ports) {
        this.Ports = Ports;
    }

    /**
     * Get <p>资源配置</p> 
     * @return Resources <p>资源配置</p>
     */
    public ResourceConfiguration getResources() {
        return this.Resources;
    }

    /**
     * Set <p>资源配置</p>
     * @param Resources <p>资源配置</p>
     */
    public void setResources(ResourceConfiguration Resources) {
        this.Resources = Resources;
    }

    /**
     * Get <p>探针配置</p> 
     * @return Probe <p>探针配置</p>
     */
    public ProbeConfiguration getProbe() {
        return this.Probe;
    }

    /**
     * Set <p>探针配置</p>
     * @param Probe <p>探针配置</p>
     */
    public void setProbe(ProbeConfiguration Probe) {
        this.Probe = Probe;
    }

    /**
     * Get <p>沙箱 DNS 配置</p> 
     * @return DNSConfig <p>沙箱 DNS 配置</p>
     */
    public DNSConfig getDNSConfig() {
        return this.DNSConfig;
    }

    /**
     * Set <p>沙箱 DNS 配置</p>
     * @param DNSConfig <p>沙箱 DNS 配置</p>
     */
    public void setDNSConfig(DNSConfig DNSConfig) {
        this.DNSConfig = DNSConfig;
    }

    /**
     * Get <p>沙箱安全上下文</p> 
     * @return SecurityContext <p>沙箱安全上下文</p>
     */
    public SecurityContext getSecurityContext() {
        return this.SecurityContext;
    }

    /**
     * Set <p>沙箱安全上下文</p>
     * @param SecurityContext <p>沙箱安全上下文</p>
     */
    public void setSecurityContext(SecurityContext SecurityContext) {
        this.SecurityContext = SecurityContext;
    }

    /**
     * Get <p>已保存的业务容器 HTTP 存活探针配置</p><p>未声明时省略此字段。重启策略为 Never 时，返回配置不代表正在执行存活探测。</p> 
     * @return LivenessProbe <p>已保存的业务容器 HTTP 存活探针配置</p><p>未声明时省略此字段。重启策略为 Never 时，返回配置不代表正在执行存活探测。</p>
     */
    public LivenessProbeConfiguration getLivenessProbe() {
        return this.LivenessProbe;
    }

    /**
     * Set <p>已保存的业务容器 HTTP 存活探针配置</p><p>未声明时省略此字段。重启策略为 Never 时，返回配置不代表正在执行存活探测。</p>
     * @param LivenessProbe <p>已保存的业务容器 HTTP 存活探针配置</p><p>未声明时省略此字段。重启策略为 Never 时，返回配置不代表正在执行存活探测。</p>
     */
    public void setLivenessProbe(LivenessProbeConfiguration LivenessProbe) {
        this.LivenessProbe = LivenessProbe;
    }

    /**
     * Get <p>已保存的业务容器重启策略</p><p>枚举值：</p><ul><li>Always： 存活探测连续失败达到阈值时，按重启配置自动重启业务容器。</li><li>Never： 不自动重启业务容器。当前仅保存存活探针配置，不执行业务存活探测。</li></ul><p>未声明策略时可省略此字段。</p> 
     * @return RestartPolicy <p>已保存的业务容器重启策略</p><p>枚举值：</p><ul><li>Always： 存活探测连续失败达到阈值时，按重启配置自动重启业务容器。</li><li>Never： 不自动重启业务容器。当前仅保存存活探针配置，不执行业务存活探测。</li></ul><p>未声明策略时可省略此字段。</p>
     */
    public String getRestartPolicy() {
        return this.RestartPolicy;
    }

    /**
     * Set <p>已保存的业务容器重启策略</p><p>枚举值：</p><ul><li>Always： 存活探测连续失败达到阈值时，按重启配置自动重启业务容器。</li><li>Never： 不自动重启业务容器。当前仅保存存活探针配置，不执行业务存活探测。</li></ul><p>未声明策略时可省略此字段。</p>
     * @param RestartPolicy <p>已保存的业务容器重启策略</p><p>枚举值：</p><ul><li>Always： 存活探测连续失败达到阈值时，按重启配置自动重启业务容器。</li><li>Never： 不自动重启业务容器。当前仅保存存活探针配置，不执行业务存活探测。</li></ul><p>未声明策略时可省略此字段。</p>
     */
    public void setRestartPolicy(String RestartPolicy) {
        this.RestartPolicy = RestartPolicy;
    }

    /**
     * Get <p>已保存的业务容器自动重启配置</p><p>未指定的子字段不返回。MaxRestarts 为 0 表示重启次数不限。</p> 
     * @return RestartConfig <p>已保存的业务容器自动重启配置</p><p>未指定的子字段不返回。MaxRestarts 为 0 表示重启次数不限。</p>
     */
    public RestartConfiguration getRestartConfig() {
        return this.RestartConfig;
    }

    /**
     * Set <p>已保存的业务容器自动重启配置</p><p>未指定的子字段不返回。MaxRestarts 为 0 表示重启次数不限。</p>
     * @param RestartConfig <p>已保存的业务容器自动重启配置</p><p>未指定的子字段不返回。MaxRestarts 为 0 表示重启次数不限。</p>
     */
    public void setRestartConfig(RestartConfiguration RestartConfig) {
        this.RestartConfig = RestartConfig;
    }

    public CustomConfigurationDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomConfigurationDetail(CustomConfigurationDetail source) {
        if (source.Image != null) {
            this.Image = new String(source.Image);
        }
        if (source.ImageRegistryType != null) {
            this.ImageRegistryType = new String(source.ImageRegistryType);
        }
        if (source.ImageDigest != null) {
            this.ImageDigest = new String(source.ImageDigest);
        }
        if (source.Command != null) {
            this.Command = new String[source.Command.length];
            for (int i = 0; i < source.Command.length; i++) {
                this.Command[i] = new String(source.Command[i]);
            }
        }
        if (source.Args != null) {
            this.Args = new String[source.Args.length];
            for (int i = 0; i < source.Args.length; i++) {
                this.Args[i] = new String(source.Args[i]);
            }
        }
        if (source.Env != null) {
            this.Env = new EnvVar[source.Env.length];
            for (int i = 0; i < source.Env.length; i++) {
                this.Env[i] = new EnvVar(source.Env[i]);
            }
        }
        if (source.Ports != null) {
            this.Ports = new PortConfiguration[source.Ports.length];
            for (int i = 0; i < source.Ports.length; i++) {
                this.Ports[i] = new PortConfiguration(source.Ports[i]);
            }
        }
        if (source.Resources != null) {
            this.Resources = new ResourceConfiguration(source.Resources);
        }
        if (source.Probe != null) {
            this.Probe = new ProbeConfiguration(source.Probe);
        }
        if (source.DNSConfig != null) {
            this.DNSConfig = new DNSConfig(source.DNSConfig);
        }
        if (source.SecurityContext != null) {
            this.SecurityContext = new SecurityContext(source.SecurityContext);
        }
        if (source.LivenessProbe != null) {
            this.LivenessProbe = new LivenessProbeConfiguration(source.LivenessProbe);
        }
        if (source.RestartPolicy != null) {
            this.RestartPolicy = new String(source.RestartPolicy);
        }
        if (source.RestartConfig != null) {
            this.RestartConfig = new RestartConfiguration(source.RestartConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Image", this.Image);
        this.setParamSimple(map, prefix + "ImageRegistryType", this.ImageRegistryType);
        this.setParamSimple(map, prefix + "ImageDigest", this.ImageDigest);
        this.setParamArraySimple(map, prefix + "Command.", this.Command);
        this.setParamArraySimple(map, prefix + "Args.", this.Args);
        this.setParamArrayObj(map, prefix + "Env.", this.Env);
        this.setParamArrayObj(map, prefix + "Ports.", this.Ports);
        this.setParamObj(map, prefix + "Resources.", this.Resources);
        this.setParamObj(map, prefix + "Probe.", this.Probe);
        this.setParamObj(map, prefix + "DNSConfig.", this.DNSConfig);
        this.setParamObj(map, prefix + "SecurityContext.", this.SecurityContext);
        this.setParamObj(map, prefix + "LivenessProbe.", this.LivenessProbe);
        this.setParamSimple(map, prefix + "RestartPolicy", this.RestartPolicy);
        this.setParamObj(map, prefix + "RestartConfig.", this.RestartConfig);

    }
}

