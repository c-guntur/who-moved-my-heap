package conf.session.shakers;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.eclipse.collections.api.list.ImmutableList;
import org.eclipse.collections.impl.list.Interval;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

@State(Scope.Thread)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Fork(2)
@Warmup(iterations = 10, time = 2)
@Measurement(iterations = 10, time = 2)
public class EscapeAnalysisLazyBenchmark
{
    private static final int COUNT = 1_000;

    @Param({"500"})
    int test;

    private final List<Integer> jdkList =
            List.copyOf(Interval.oneTo(COUNT));
    private final ImmutableList<Integer> ecList =
            Interval.oneTo(COUNT).toImmutableList();

    @Benchmark
    public boolean jdkAnyMatch()
    {
        return jdkList.stream()
                .anyMatch(each -> each.equals(test));
    }

    @Benchmark
    public boolean ecLazyAnySatisfy()
    {
        return ecList.asLazy()
                .anySatisfy(each -> each.equals(test));
    }

    @Benchmark
    public boolean jdkAllMatch()
    {
        return jdkList.stream()
                .allMatch(each -> each < test);
    }

    @Benchmark
    public boolean ecLazyAllSatisfy()
    {
        return ecList.asLazy()
                .allSatisfy(each -> each < test);
    }

    @Benchmark
    public boolean jdkNoneMatch()
    {
        return jdkList.stream()
                .noneMatch(each -> each > test);
    }

    @Benchmark
    public boolean ecLazyNoneSatisfy()
    {
        return ecList.asLazy()
                .noneSatisfy(each -> each > test);
    }

    @Benchmark
    public Integer jdkFindFirst()
    {
        return jdkList.stream()
                .filter(each -> each.equals(test))
                .findFirst()
                .orElse(null);
    }

    @Benchmark
    public Integer ecLazyDetect()
    {
        return ecList.asLazy()
                .detect(each -> each.equals(test));
    }

    @Benchmark
    public long jdkCount()
    {
        return jdkList.stream()
                .filter(each -> each.equals(test))
                .count();
    }

    @Benchmark
    public int ecLazyCount()
    {
        return ecList.asLazy()
                .count(each -> each.equals(test));
    }
}
