using System;
using System.Threading.Tasks;

namespace Demo
{
    // POSITIVE: Task.Run on every iteration. Expect cs-task-run-in-loop.
    public class CsTaskRunInLoop
    {
        public void Spawn(int n)
        {
            for (int i = 0; i < n; i++)
            {
                Task.Run(() => Console.WriteLine("work"));
            }
        }
    }
}
